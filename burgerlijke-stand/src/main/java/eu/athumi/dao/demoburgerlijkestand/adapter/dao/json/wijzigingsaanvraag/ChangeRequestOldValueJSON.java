package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.wijzigingsaanvraag;

import java.time.LocalDateTime;

/**
 * De waarde in de aangifte overlijden op het moment dat de wijzigingsaanvraag werd ingediend.
 * dateTime voor DECLARATION_TIME en DECEASE_TIME, placeOfDeath voor PLACE_OF_DEATH.
 */
public record ChangeRequestOldValueJSON(LocalDateTime dateTime, PlaceOfDeathJSON placeOfDeath) {
}
