package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json;

import java.time.LocalDateTime;

import static eu.athumi.dao.demoburgerlijkestand.adapter.dao.parsing.TijdstipParser.parseLocalDateTime;

/**
 * @param tijdstipOverlijden   tijdstip overlijden zoals oorspronkelijk aangegeven door de arts, vóór aanvaarde wijzigingsaanvragen. Null wanneer onbekend.
 * @param tijdstipVaststelling tijdstip vaststelling zoals oorspronkelijk ingediend door de arts, vóór aanvaarde wijzigingsaanvragen. Null zonder vaststelling door een arts.
 */
public record VaststellingGegevensJSON(
        String naam,
        String voornaam,
        Geslacht geslacht,
        String rijksregisternummer,
        LocalDateTime tijdstipOverlijden,
        LocalDateTime tijdstipVaststelling
) {
    public String parsedTijdstipOverlijden() {
        return parseLocalDateTime(tijdstipOverlijden);
    }

    public String parsedTijdstipVaststelling() {
        return parseLocalDateTime(tijdstipVaststelling);
    }
}
