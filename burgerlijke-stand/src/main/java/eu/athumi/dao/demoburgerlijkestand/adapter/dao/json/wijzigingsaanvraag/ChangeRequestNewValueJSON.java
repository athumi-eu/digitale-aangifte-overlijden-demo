package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.wijzigingsaanvraag;

import java.time.LocalDateTime;

/**
 * De waarde waarnaar de arts de aangifte overlijden wil wijzigen.
 * dateTime voor DECLARATION_TIME en DECEASE_TIME (null wanneer het tijdstip onbekend is), placeOfDeath voor PLACE_OF_DEATH.
 */
public record ChangeRequestNewValueJSON(LocalDateTime dateTime, PlaceOfDeathJSON placeOfDeath) {
}
