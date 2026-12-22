package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.wijzigingsaanvraag;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Wijzigingsaanvraag van de arts over de ingediende aangifte overlijden, met één of meer wijzigingen.
 * Het lokaal bestuur aanvaardt de aanvraag in één keer, met al haar wijzigingen.
 * Zie GET /burgerlijke-stand/v1/dossiers/{dossiernummer}/change-requests
 */
public record ChangeRequestJSON(
        UUID id,
        String caseNumber,
        ChangeRequestStatus status,
        String explanation,
        DoctorJSON submittedBy,
        LocalDateTime submittedOn,
        LocalDateTime modifiedOn,
        List<ChangeJSON> changes,
        LocalDateTime acceptedOn,
        String acceptanceMessage
) {

    public boolean isOpen() {
        return status == ChangeRequestStatus.OPEN;
    }

    /** Het attest is enkel beschikbaar voor open en aanvaarde aanvragen; anders geeft de API 404. */
    public boolean heeftAttest() {
        return status == ChangeRequestStatus.OPEN || status == ChangeRequestStatus.ACCEPTED;
    }
}
