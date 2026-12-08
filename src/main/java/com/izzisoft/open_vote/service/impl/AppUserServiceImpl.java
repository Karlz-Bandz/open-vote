package com.izzisoft.open_vote.service.impl;

import com.izzisoft.open_vote.dto.AppUserResponse;
import com.izzisoft.open_vote.repo.AppUserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppUserServiceImpl {

    private final AppUserRepo appUserRepo;

    public AppUserServiceImpl(AppUserRepo appUserRepo) {
        this.appUserRepo = appUserRepo;
    }

    public List<AppUserResponse> getAllUsers() {
        return this.appUserRepo.findAll()
                .stream()
                .map(user -> new AppUserResponse(user.getId(), user.getEmail()))
                .toList();
    }
}
