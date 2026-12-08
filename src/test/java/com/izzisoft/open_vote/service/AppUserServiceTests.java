package com.izzisoft.open_vote.service;

import com.izzisoft.open_vote.dto.AppUserResponse;
import com.izzisoft.open_vote.service.impl.AppUserServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class AppUserServiceTests {

    @Autowired
    private AppUserServiceImpl appUserService;

    @Test
    void getAllUsersTest() {
        List<AppUserResponse> foundUsers = this.appUserService.getAllUsers();
        assertEquals(3, foundUsers.size());
    }
}
