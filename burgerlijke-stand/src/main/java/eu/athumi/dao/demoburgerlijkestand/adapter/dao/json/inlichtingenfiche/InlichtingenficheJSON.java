package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.inlichtingenfiche;

import java.time.LocalDateTime;
import java.util.List;

public record InlichtingenficheJSON(
    // INLICHTINGENFICHE_V1/V2/V3; String because the API may add new versions
    String type,
    LocalDateTime aanmaakDatum,
    LocalDateTime wijzigingDatum,
    VerwerkingstermijnJSON verwerkingstermijn,
    List<DocumentJSON> documenten,
    BegraafplaatsJSON begraafplaats,
    CrematieJSON crematie,
    AsWettelijkePartnerJSON asWettelijkePartner,
    InformatieAkteLevenloosKindJSON informatieAkteLevenloosKind,
    Boolean schenkingLichaamAanWetenschap
) {


}
