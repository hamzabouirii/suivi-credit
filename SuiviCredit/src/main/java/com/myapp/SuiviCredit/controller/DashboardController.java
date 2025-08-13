package com.myapp.SuiviCredit.controller;

import com.myapp.SuiviCredit.dto.DashboardStatsDto;
import com.myapp.SuiviCredit.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/stats")
    public DashboardStatsDto getStats() {
        return dashboardService.getDashboardStats();
    }
}
