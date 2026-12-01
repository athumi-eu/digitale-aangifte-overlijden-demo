package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json;

public record VaststellingGegevensJSON(
        String naam,
        String voornaam,
        Geslacht geslacht,
        String rijksregisternummer,
        Boolean isIdentiteitOnbekend,
        String beschrijvingOverledene,
        String beschrijvingVindplaats
) {
    public String identiteitOnbekendTekst() {
        if (isIdentiteitOnbekend == null) {
            return "/";
        }
        return isIdentiteitOnbekend ? "Onbekend" : "Gekend";
    }
}
