package com.izzisoft.open_vote.dto;

import java.util.Set;

public record AddCandidatesRequest(
        Long electionId,
        Set<Long> candidateIds
) {
}
