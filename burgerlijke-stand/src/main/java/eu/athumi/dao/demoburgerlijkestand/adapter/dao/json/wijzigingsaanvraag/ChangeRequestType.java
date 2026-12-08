package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.wijzigingsaanvraag;

public enum ChangeRequestType {
    DECLARATION_TIME("Tijdstip vaststelling"),
    DECEASE_TIME("Tijdstip overlijden"),
    PLACE_OF_DEATH("Plaats overlijden"),
    WRONG_PERSON("Verkeerde persoon");

    private final String omschrijving;

    ChangeRequestType(String omschrijving) {
        this.omschrijving = omschrijving;
    }

    public String getOmschrijving() {
        return omschrijving;
    }
}
