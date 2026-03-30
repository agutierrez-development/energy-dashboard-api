package com.energy.dashboard.controller;

import com.energy.dashboard.data.DataProvider;
import com.energy.dashboard.model.EnergyResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/energy")
public class EnergyController {

    private final DataProvider dataProvider;

    public EnergyController(DataProvider dataProvider) {
        this.dataProvider = dataProvider;
    }

    @GetMapping("/{userId}")
    public EnergyResponse getEnergyData(
            @PathVariable int userId,
            @RequestParam(value = "period", defaultValue = "month") String period) {
        return dataProvider.getEnergyData(userId, period);
    }
}
