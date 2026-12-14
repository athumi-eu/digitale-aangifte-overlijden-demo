package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json;


import com.fasterxml.jackson.annotation.JsonAlias;
import eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.aanvulling.DossierAanvullingJSON;
import eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.historiek.DossierGebeurtenis;
import eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.inlichtingenfiche.InlichtingenficheJSON;
import eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.moeder.MoederJSON;
import eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.overlijden.OverlijdenJSON;
import eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.toestemming.UitvaartJSON;
import eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.verantwoordelijk.LokaalBestuurVanBehandeling;
import eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.verrijking.rijksregister.VerrijkingRijksregisterJSON;
import eu.athumi.dao.demoburgerlijkestand.adapter.dao.parsing.ToestemmingParser;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import static eu.athumi.dao.demoburgerlijkestand.adapter.dao.parsing.TijdstipParser.parseLocalDateTime;

public record DossierBurgerlijkeStandJSON(
        String id,
        DossierStatus dossierStatus,
        LokaalBestuurVanBehandeling lokaalBestuurVanBehandeling,
        URI verslagDetailURL,
        VaststellingType vaststellingType,
        VaststellingGegevensJSON vaststellingGegevens,
        Boolean isIdentiteitOnbekend,
        String beschrijvingOverledene,
        String beschrijvingVindplaats,
        String naam,
        String voornaam,
        Geslacht geslacht,
        String rijksregisternummer,
        InwonerschapJSON inwonerschap,
        OverlijdenJSON overlijden,
        HuwelijkJSON huwelijk,
        MoederJSON moeder,
        GeboorteJSON geboorte,
        OverlijdensToestandJSON medischeToestand,
        LocalDateTime afgeslotenOp,
        LocalDateTime heropendOp,
        LocalDateTime verwijderdOp,
        LocalDateTime ingediendOp,
        DossierAanvullingJSON aanvulling,
        VerrijkingRijksregisterJSON verrijkingRijksregister,
        UitvaartOndernemerJSON uitvaartOndernemer,
        UitvaartOndernemerJSON vorigeUitvaartOndernemer,
        InlichtingenficheJSON inlichtingenfiche,
        List<DossierGebeurtenis> historiek,
        URI laatsteWilsbeschikkingURI,
        URI andereLaatsteWilsbeschikkingUri,
        LocalDateTime laatsteWijziging,
        LocalDateTime laatsteWijzigingArts,
        LocalDateTime laatsteBevragingRijksregister,
        LocalDateTime laatsteWilsbeschikkingGearchiveerdOp,
        String redenAfsluiting,
        String redenBurgeraanvraag,
        UitvaartJSON uitvaartAfhandeling
) implements Type {
    @Override
    public String type() {
        return "Persoon";
    }

    public String parsedAfgeslotenOp() {
        return parseLocalDateTime(afgeslotenOp);
    }

    public String parsedHeropendOp() {
        return parseLocalDateTime(heropendOp);
    }

    public String parsedVerwijderdOp() {
        return parseLocalDateTime(verwijderdOp);
    }

    public String parsedIngediendOp() {
        return parseLocalDateTime(ingediendOp);
    }

    public String parsedLaatsteWijziging() {
        return parseLocalDateTime(laatsteWijziging);
    }

    public String parsedLaatsteWijzigingArts() {
        return parseLocalDateTime(laatsteWijzigingArts);
    }

    public String parsedLaatsteBevragingRijksregister() {
        return parseLocalDateTime(laatsteBevragingRijksregister);
    }

    public String parsedlaatsteWilsbeschikkingGearchiveerdOp() {
        return parseLocalDateTime(laatsteWilsbeschikkingGearchiveerdOp);
    }

    public String identiteitOnbekendTekst() {
        if (isIdentiteitOnbekend == null) {
            return "/";
        }
        return isIdentiteitOnbekend ? "Onbekend" : "Gekend";
    }

    public boolean hasStatus(String status) {
        return DossierStatus.valueOf(status).equals(this.dossierStatus);
    }

    public ToestemmingParser toestemmingParser() {
        return new ToestemmingParser(Objects.isNull(uitvaartAfhandeling) ? null : uitvaartAfhandeling.toestemmingData());
    }
}
