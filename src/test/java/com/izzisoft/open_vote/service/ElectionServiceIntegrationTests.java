package com.izzisoft.open_vote.service;

import com.izzisoft.open_vote.dto.CreateElectionRequest;
import com.izzisoft.open_vote.dto.CreateElectionResponse;
import com.izzisoft.open_vote.dto.ElectionResponse;
import com.izzisoft.open_vote.model.Election;
import com.izzisoft.open_vote.model.ElectionStatus;
import com.izzisoft.open_vote.repo.ElectionRepo;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
class ElectionServiceIntegrationTests {

    @Autowired
    private ElectionService electionService;

    @Autowired
    private ElectionRepo electionRepo;

    @Test
    void addCandidatesTest() {
        Set<Long> casndidateIds = Set.of(1L, 3L);

        electionService.addCandidates(1L, casndidateIds);
        ElectionResponse foundElection = electionService.getElectionById(1L);

        assertEquals(2, foundElection.candidates().size());
    }

    @Test
    void getElectionByIdTest() {
        ElectionResponse foundElection = electionService.getElectionById(1L);
        assertEquals("Test Election", foundElection.title());
    }

    @Test
    void getAllElectionsTest() {
        List<ElectionResponse> elections = electionService.getAllElections();
        assertEquals(2, elections.size());
    }

    @Test
    void createElectionTest() {
        CreateElectionRequest createElectionRequest = new CreateElectionRequest(
                "Title",
                LocalDateTime.of(2026, 10, 1, 10, 0),
                LocalDateTime.of(2026, 10, 10, 20, 0)
        );

        CreateElectionResponse createElectionResponse = electionService.createElection(createElectionRequest);

        assertEquals("Title", createElectionResponse.title());
    }

    @Test
    void deleteElectionTest() {
        electionService.deleteElection(2L);
        Optional<Election> foundElection = electionRepo.findById(2L);
        assertEquals(Optional.empty(), foundElection);
    }

    @Test
    void updateStartDateTest() {
        LocalDateTime newDate = LocalDateTime.of(2025, 10, 3, 10, 10);

        electionService.updateStartDate(1L, newDate);

        Election foundElection = electionRepo.findById(1L)
                .orElseThrow();

        assertEquals(newDate, foundElection.getStartDate());
    }

    @Test
    void updateEndDateTest() {
        LocalDateTime newDate = LocalDateTime.of(2025, 10, 3, 10, 10);

        electionService.updateEndDate(1L, newDate);

        Election foundElection = electionRepo.findById(1L)
                .orElseThrow();

        assertEquals(newDate, foundElection.getEndDate());
    }

    @Test
    void updateTitleTest() {
        String newTitle = "test66";

        electionService.updateTitle(1L, newTitle);

        Election foundElection = electionRepo.findById(1L)
                .orElseThrow();

        assertEquals(newTitle, foundElection.getTitle());
    }

    @Test
    void updateStatusTest() {
        ElectionStatus newStatus = ElectionStatus.FINISHED;

        electionService.updateStatus(1L, newStatus);

        Election foundElection = electionRepo.findById(1L)
                .orElseThrow();

        assertEquals(newStatus, foundElection.getElectionStatus());
    }
}
