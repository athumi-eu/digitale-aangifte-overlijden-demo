package eu.athumi.dao.demoburgerlijkestand.adapter.dao;

import eu.athumi.dao.demoburgerlijkestand.adapter.dao.configuration.RestClientProvider;
import eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.wijzigingsaanvraag.ChangeRequestJSON;
import eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.wijzigingsaanvraag.ChangedChangeRequestsJSON;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.client.HttpClientErrorException;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME;
import static java.util.Optional.ofNullable;

@Controller
@SessionAttributes("kbonummer")
public class WijzigingsaanvraagDao {

    private static final ZoneId BRUSSEL = ZoneId.of("Europe/Brussels");
    private static final int MAX_PAGINAS = 50;

    private final RestClientProvider securedWebClient;
    @Value("${dao.service.connection-url}")
    private String daoServiceUrl;

    public WijzigingsaanvraagDao(RestClientProvider securedWebClient) {
        this.securedWebClient = securedWebClient;
    }

    @GetMapping(value = "/wijzigingsaanvragen")
    public String wijzigingsaanvragen(
            Model model,
            HttpSession session,
            @RequestParam String kbonummer,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime van,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime tot
    ) {
        model.addAttribute("kbonummer", kbonummer);
        session.setAttribute("kbonummer", kbonummer);

        if (van == null) {
            model.addAttribute("wijzigingsaanvragen", List.of());
            return "wijzigingsaanvragen";
        }

        try {
            OffsetDateTime totMetOffset = ofNullable(tot).map(t -> t.atZone(BRUSSEL).toOffsetDateTime()).orElse(null);
            OffsetDateTime from = van.atZone(BRUSSEL).toOffsetDateTime();
            // Bij paginering is "from" inclusief: de volgende pagina begint opnieuw met de aanvragen op lastModifiedOn.
            Map<UUID, ChangeRequestJSON> aanvragen = new LinkedHashMap<>();
            Long totaal = null;
            ChangedChangeRequestsJSON response;
            int pagina = 0;
            do {
                response = haalOp(kbonummer, from, totMetOffset);
                if (totaal == null) {
                    totaal = response.totalCount();
                }
                ofNullable(response.changeRequests()).orElse(List.of())
                        .forEach(aanvraag -> aanvragen.putIfAbsent(aanvraag.id(), aanvraag));
                from = response.lastModifiedOn();
                pagina++;
            } while (response.hasMore() && from != null && pagina < MAX_PAGINAS);

            model.addAttribute("wijzigingsaanvragen", List.copyOf(aanvragen.values()));
            model.addAttribute("totaal", totaal);
            model.addAttribute("onvolledig", response.hasMore());
        } catch (HttpClientErrorException ex) {
            model.addAttribute("wijzigingsaanvragen", List.of());
            model.addAttribute("fout", ex.getStatusCode() + " " + ex.getResponseBodyAsString());
        }

        return "wijzigingsaanvragen";
    }

    private ChangedChangeRequestsJSON haalOp(String kbonummer, OffsetDateTime from, OffsetDateTime to) {
        String url = daoServiceUrl + "/burgerlijke-stand/v1/change-requests"
                + "?enterpriseNumber=" + encode(kbonummer)
                + "&from=" + encode(from.format(ISO_OFFSET_DATE_TIME))
                + ofNullable(to).map(t -> "&to=" + encode(t.format(ISO_OFFSET_DATE_TIME))).orElse("");

        return securedWebClient.getRestClient(kbonummer)
                .get()
                .uri(URI.create(url))
                .retrieve()
                .body(ChangedChangeRequestsJSON.class);
    }

    private static String encode(String waarde) {
        return URLEncoder.encode(waarde, StandardCharsets.UTF_8);
    }
}
