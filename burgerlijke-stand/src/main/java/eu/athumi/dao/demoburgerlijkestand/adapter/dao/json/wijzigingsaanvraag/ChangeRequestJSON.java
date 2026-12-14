package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.wijzigingsaanvraag;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Wijzigingsaanvraag van de arts over de ingediende aangifte overlijden.
 * Zie GET /burgerlijke-stand/v1/dossiers/{dossiernummer}/change-requests
 */
public record ChangeRequestJSON(
        UUID id,
        String caseNumber,
        ChangeRequestType type,
        ChangeRequestStatus status,
        String explanation,
        DoctorJSON submittedBy,
        LocalDateTime submittedOn,
        LocalDateTime modifiedOn,
        ChangeRequestOldValueJSON oldValue,
        ChangeRequestNewValueJSON newValue,
        LocalDateTime acceptedOn,
        String acceptanceMessage
) {

    public boolean isOpen() {
        return status == ChangeRequestStatus.OPEN;
    }
}
