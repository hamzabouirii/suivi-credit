package com.myapp.SuiviCredit.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardStatsDto {
    private long totalClients;
    private long totalAgents;
    private long totalCredits;
    private long creditsEnCours;
    private long creditsTermines;
    private long creditsEnRetard;
}
