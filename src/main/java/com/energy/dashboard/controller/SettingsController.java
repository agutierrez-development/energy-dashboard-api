package com.energy.dashboard.controller;

import com.energy.dashboard.data.DataProvider;
import com.energy.dashboard.model.ThresholdSetting;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/settings")
public class SettingsController {

    private final DataProvider dataProvider;

    public SettingsController(DataProvider dataProvider) {
        this.dataProvider = dataProvider;
    }

    @GetMapping("/threshold")
    public ThresholdSetting getThreshold() {
        return new ThresholdSetting(dataProvider.getAlertThreshold());
    }

    @PutMapping("/threshold")
    public ThresholdSetting updateThreshold(@RequestBody ThresholdSetting setting) {
        dataProvider.setAlertThreshold(setting.getThreshold());
        return new ThresholdSetting(dataProvider.getAlertThreshold());
    }
}
