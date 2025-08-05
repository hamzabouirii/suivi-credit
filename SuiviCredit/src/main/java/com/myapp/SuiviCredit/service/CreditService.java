package com.myapp.SuiviCredit.service;

import com.myapp.SuiviCredit.dto.CreditDto;
import com.myapp.SuiviCredit.dto.EcheanceDto;
import com.myapp.SuiviCredit.entities.Credit;
import com.myapp.SuiviCredit.entities.Echeance;

import java.util.List;

public interface CreditService {
    void ajouterCredit(CreditDto dto);
    void supprimerCredit(Long creditId);
    List<CreditDto> getCreditsByClientCin(String cin);
    List<CreditDto> getCreditsByUsername(String email);
    public List<EcheanceDto> getEcheancesParCreditID(Long creditId);
    void payerEcheanceEtMettreAJourStatut(Long echeanceId);


}
