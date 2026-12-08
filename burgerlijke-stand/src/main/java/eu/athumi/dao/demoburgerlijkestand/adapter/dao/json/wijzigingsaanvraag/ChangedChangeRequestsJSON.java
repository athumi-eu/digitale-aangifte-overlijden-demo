package eu.athumi.dao.demoburgerlijkestand.adapter.dao.json.wijzigingsaanvraag;

import java.time.OffsetDateTime;
import java.util.List;

public record ChangedChangeRequestsJSON(
        boolean hasMore,
        OffsetDateTime lastModifiedOn,
        List<ChangeRequestJSON> changeRequests,
        long totalCount
) {
}
