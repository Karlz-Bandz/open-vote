package com.izzisoft.open_vote.controller;

import com.izzisoft.open_vote.dto.AppUserResponse;
import com.izzisoft.open_vote.service.impl.AppUserServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class AppUserController {

    private final AppUserServiceImpl appUserService;

    public AppUserController(AppUserServiceImpl appUserService) {
        this.appUserService = appUserService;
    }

    @GetMapping
    public ResponseEntity<List<AppUserResponse>> getAllUsers() {
        return new ResponseEntity<>(this.appUserService.getAllUsers(), HttpStatus.OK);
    }
}
