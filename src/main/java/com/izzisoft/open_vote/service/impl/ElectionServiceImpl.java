package com.izzisoft.open_vote.service.impl;

import com.izzisoft.open_vote.dto.*;
import com.izzisoft.open_vote.exception.ElectionNotFoundException;
import com.izzisoft.open_vote.exception.TitleAlreadyExistsException;
import com.izzisoft.open_vote.model.AppUser;
import com.izzisoft.open_vote.model.Election;
import com.izzisoft.open_vote.model.ElectionStatus;
import com.izzisoft.open_vote.repo.AppUserRepo;
import com.izzisoft.open_vote.repo.ElectionRepo;
import com.izzisoft.open_vote.service.ElectionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
public class ElectionServiceImpl implements ElectionService {

    private final ElectionRepo electionRepo;

    private final AppUserRepo appUserRepo;

    public ElectionServiceImpl(ElectionRepo electionRepo, AppUserRepo appUserRepo) {
        this.electionRepo = electionRepo;
        this.appUserRepo = appUserRepo;
    }

    @Transactional
    @Override
    public void addCandidates(Long electionId, Set<Long> candidateIds) {
        Election foundElection = electionRepo.findById(electionId)
                .orElseThrow(() -> new ElectionNotFoundException("Election not found!"));

        List<AppUser> candidates = this.appUserRepo.findAllById(candidateIds);

        foundElection.getCandidates().clear();
        foundElection.getCandidates().addAll(candidates);
    }

    @Override
    public ElectionResponse getElectionById(Long id) {
        Election foundElection = electionRepo.findById(id)
                .orElseThrow(() -> new ElectionNotFoundException("Election not found!"));

        List<CandidateResponse> candidates = foundElection.getCandidates()
                .stream()
                .map(candidate -> new CandidateResponse(
                        candidate.getId(),
                        candidate.getEmail()
                ))
                .toList();

        return new ElectionResponse(
                foundElection.getId(),
                foundElection.getTitle(),
                foundElection.getElectionStatus(),
                foundElection.getStartDate(),
                foundElection.getEndDate(),
                candidates
        );
    }

    @Override
    public List<ElectionResponse> getAllElections() {
        return electionRepo.findAll()
                .stream()
                .map(election -> {
                            List<CandidateResponse> candidates = election.getCandidates()
                                    .stream()
                                    .map(candidate -> new CandidateResponse(
                                            candidate.getId(),
                                            candidate.getEmail()
                                    ))
                                    .toList();

                            return new ElectionResponse(
                                    election.getId(),
                                    election.getTitle(),
                                    election.getElectionStatus(),
                                    election.getStartDate(),
                                    election.getEndDate(),
                                    candidates
                            );
                        }
                )
                .toList();
    }

    @Override
    public CreateElectionResponse createElection(CreateElectionRequest createElectionRequest) {

        checkTitleDuplicate(createElectionRequest.title());

        Election election = new Election();
        election.setTitle(createElectionRequest.title());
        election.setStartDate(createElectionRequest.startDate());
        election.setEndDate(createElectionRequest.endDate());
        election.setElectionStatus(ElectionStatus.OPENED);
        electionRepo.save(election);

        return new CreateElectionResponse(
                election.getTitle(),
                election.getStartDate(),
                election.getEndDate(),
                election.getElectionStatus()
        );
    }

    @Override
    public void deleteElection(Long electionId) {
        electionRepo.deleteById(electionId);
    }

    @Transactional
    @Override
    public void updateStartDate(Long electionId, LocalDateTime newStartDate) {
        Election foundElection = electionRepo.findById(electionId)
                .orElseThrow(() -> new ElectionNotFoundException("Election not found!"));

        foundElection.setStartDate(newStartDate);
    }

    @Transactional
    @Override
    public void updateEndDate(Long electionId, LocalDateTime newEndDate) {
        Election foundElection = electionRepo.findById(electionId)
                .orElseThrow(() -> new ElectionNotFoundException("Election not found!"));

        foundElection.setEndDate(newEndDate);
    }

    @Transactional
    @Override
    public void updateTitle(Long electionId, String newTitle) {

        checkTitleDuplicate(newTitle);

        Election foundElection = electionRepo.findById(electionId)
                .orElseThrow(() -> new ElectionNotFoundException("Election not found!"));

        foundElection.setTitle(newTitle);
    }

    @Transactional
    @Override
    public void updateStatus(Long electionId, ElectionStatus newStatus) {
        Election foundElection = electionRepo.findById(electionId)
                .orElseThrow(() -> new ElectionNotFoundException("Election not found!"));

        foundElection.setElectionStatus(newStatus);
    }

    private void checkTitleDuplicate(String newTitle) {
        if (electionRepo.existsByTitle(newTitle)) {
            throw new TitleAlreadyExistsException("Title already exists!");
        }
    }
}
