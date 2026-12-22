package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.wijzigingsaanvraag;

import java.util.Map;

/**
 * @param description een taalstring: ofwel een String, ofwel een Map van taalcode naar String
 * @param hospitalName naam van het ziekenhuis, null wanneer de plaats geen ziekenhuis is of de naam niet gekend is
 */
public record PlaceOfDeathJSON(String type, Object description, String hospitalName, AddressJSON address) {

    public String descriptionText() {
        if (description instanceof Map<?, ?> map) {
            Object nl = map.get("nl");
            return nl != null ? nl.toString() : map.values().stream().findFirst().map(Object::toString).orElse(null);
        }
        return description == null ? null : description.toString();
    }
}
