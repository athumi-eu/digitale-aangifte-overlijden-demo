package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.wijzigingsaanvraag;

/**
 * Eén gewijzigd gegeven binnen een wijzigingsaanvraag.
 * oldValue en newValue zijn null voor WRONG_PERSON.
 */
public record ChangeJSON(
        ChangeRequestType type,
        ChangeRequestOldValueJSON oldValue,
        ChangeRequestNewValueJSON newValue
) {
}
