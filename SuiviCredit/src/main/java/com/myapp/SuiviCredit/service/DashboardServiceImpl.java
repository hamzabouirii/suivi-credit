package com.myapp.SuiviCredit.service;

import com.myapp.SuiviCredit.dto.DashboardStatsDto;
import com.myapp.SuiviCredit.enumeration.StatutCredit;
import com.myapp.SuiviCredit.repository.AgentRepository;
import com.myapp.SuiviCredit.repository.ClientRepository;
import com.myapp.SuiviCredit.repository.CreditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final ClientRepository clientRepo;
    private final AgentRepository agentRepo;
    private final CreditRepository creditRepo;

    @Override
    public DashboardStatsDto getDashboardStats() {
        long totalClients = clientRepo.count();
        long totalAgents = agentRepo.count();
        long totalCredits = creditRepo.count();
        long enCours = creditRepo.countByStatut(StatutCredit.EN_COURS);
        long termines = creditRepo.countByStatut(StatutCredit.TERMINE);
        long enRetard = creditRepo.countByStatut(StatutCredit.EN_RETARD);

        return new DashboardStatsDto(totalClients, totalAgents, totalCredits, enCours, termines, enRetard);
    }
}
