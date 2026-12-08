package com.izzisoft.open_vote.service;

import com.izzisoft.open_vote.dto.CreateElectionRequest;
import com.izzisoft.open_vote.dto.CreateElectionResponse;
import com.izzisoft.open_vote.dto.ElectionResponse;
import com.izzisoft.open_vote.model.ElectionStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

public interface ElectionService {

    void addCandidates(Long electionId, Set<Long> candidateIds);

    ElectionResponse getElectionById(Long id);

    List<ElectionResponse> getAllElections();

    CreateElectionResponse createElection(CreateElectionRequest createElectionRequest);

    void deleteElection(Long electionId);

    void updateStartDate(Long electionId, LocalDateTime newStartDate);

    void updateEndDate(Long electionId, LocalDateTime newEndDate);

    void updateTitle(Long electionId, String newTitle);

    void updateStatus(Long electionId, ElectionStatus newStatus);
}
