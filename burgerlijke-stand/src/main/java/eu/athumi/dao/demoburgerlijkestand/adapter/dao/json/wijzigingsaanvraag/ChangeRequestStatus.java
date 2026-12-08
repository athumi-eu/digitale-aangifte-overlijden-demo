package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.wijzigingsaanvraag;

public enum ChangeRequestStatus {
    OPEN("Open"),
    ACCEPTED("Aanvaard"),
    REPLACED("Vervangen"),
    LAPSED("Vervallen");

    private final String omschrijving;

    ChangeRequestStatus(String omschrijving) {
        this.omschrijving = omschrijving;
    }

    public String getOmschrijving() {
        return omschrijving;
    }
}
