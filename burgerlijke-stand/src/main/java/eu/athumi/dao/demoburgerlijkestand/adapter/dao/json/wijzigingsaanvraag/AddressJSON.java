package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.wijzigingsaanvraag;

import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public record AddressJSON(
        String street,
        String houseNumber,
        String box,
        String postalCode,
        String nisCode,
        String municipalityName,
        String description
) {

    public String formatted() {
        String straat = Stream.of(street, houseNumber, box == null ? null : "bus " + box)
                .filter(Objects::nonNull).collect(Collectors.joining(" "));
        String gemeente = Stream.of(postalCode, municipalityName)
                .filter(Objects::nonNull).collect(Collectors.joining(" "));
        return Stream.of(straat, gemeente, description)
                .filter(s -> s != null && !s.isBlank()).collect(Collectors.joining(", "));
    }
}
