package com.energy.dashboard.controller;

import com.energy.dashboard.data.DataProvider;
import com.energy.dashboard.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final DataProvider dataProvider;

    public UserController(DataProvider dataProvider) {
        this.dataProvider = dataProvider;
    }

    @GetMapping
    public List<User> getUsers() {
        return dataProvider.getUsers();
    }

    @GetMapping("/search")
    public List<User> searchUsers(@RequestParam("q") String query) {
        return dataProvider.searchUsers(query);
    }
}
