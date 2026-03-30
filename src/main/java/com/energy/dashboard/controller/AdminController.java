package com.energy.dashboard.controller;

import com.energy.dashboard.data.DataProvider;
import com.energy.dashboard.model.DisplayNameSetting;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final DataProvider dataProvider;

    public AdminController(DataProvider dataProvider) {
        this.dataProvider = dataProvider;
    }

    @GetMapping("/displayName")
    public DisplayNameSetting getDisplayName() {
        return new DisplayNameSetting(dataProvider.getAdminDisplayName());
    }

    @PutMapping("/displayName")
    public DisplayNameSetting updateDisplayName(@RequestBody DisplayNameSetting setting) {
        dataProvider.setAdminDisplayName(setting.getDisplayName());
        return new DisplayNameSetting(dataProvider.getAdminDisplayName());
    }
}
