package com.izzisoft.open_vote.dto;

import com.izzisoft.open_vote.model.ElectionStatus;

import java.time.LocalDateTime;
import java.util.List;

public record ElectionResponse(
        Long id,
        String title,
        ElectionStatus status,
        LocalDateTime startDate,
        LocalDateTime endDate,
        List<CandidateResponse> candidates
) {
}
