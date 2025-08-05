package com.myapp.SuiviCredit.controller;

import com.myapp.SuiviCredit.dto.CreditDto;
import com.myapp.SuiviCredit.dto.EcheanceDto;
import com.myapp.SuiviCredit.entities.Credit;
import com.myapp.SuiviCredit.entities.Echeance;
import com.myapp.SuiviCredit.repository.EcheanceRepository;
import com.myapp.SuiviCredit.service.CreditService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/credits")
@RequiredArgsConstructor
public class CreditController {

    private final CreditService creditService;
    private final EcheanceRepository echeanceRepo;


    @PostMapping
    public void ajouter(@RequestBody CreditDto dto) {
        creditService.ajouterCredit(dto);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        creditService.supprimerCredit(id);
    }


    @GetMapping("/client/{cin}")
    public List<CreditDto> getCreditsParClient(@PathVariable String cin) {
        return creditService.getCreditsByClientCin(cin);
    }







    @GetMapping("/client/me")
    public List<CreditDto> getCreditsForCurrentClient(@AuthenticationPrincipal Jwt jwt) {
        String username = jwt.getClaimAsString("preferred_username");
        return creditService.getCreditsByUsername(username);  // basé sur username maintenant
    }





    @GetMapping("/credit/{creditId}")
    public List<EcheanceDto> getEcheancesByCredit(@PathVariable Long creditId) {
        return creditService.getEcheancesParCreditID(creditId);
    }

    @PutMapping("echeances/{echeanceId}/payer")
    public void payerEcheance(@PathVariable Long echeanceId) {
        creditService.payerEcheanceEtMettreAJourStatut(echeanceId);
    }



}


