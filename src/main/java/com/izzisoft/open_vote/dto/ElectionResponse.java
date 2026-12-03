package com.izzisoft.open_vote.dto;

import com.izzisoft.open_vote.model.ElectionStatus;

import java.time.LocalDateTime;

public record ElectionResponse(
        Long id,
        String title,
        ElectionStatus status,
        LocalDateTime startDate,
        LocalDateTime endDate
) {
}
