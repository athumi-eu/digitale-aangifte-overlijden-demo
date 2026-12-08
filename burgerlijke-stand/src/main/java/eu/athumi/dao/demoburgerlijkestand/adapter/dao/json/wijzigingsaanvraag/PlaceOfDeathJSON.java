package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.wijzigingsaanvraag;

import java.util.Map;

/**
 * @param description een taalstring: ofwel een String, ofwel een Map van taalcode naar String
 */
public record PlaceOfDeathJSON(String type, Object description, AddressJSON address) {

    public String descriptionText() {
        if (description instanceof Map<?, ?> map) {
            Object nl = map.get("nl");
            return nl != null ? nl.toString() : map.values().stream().findFirst().map(Object::toString).orElse(null);
        }
        return description == null ? null : description.toString();
    }
}
