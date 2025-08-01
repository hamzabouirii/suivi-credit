package com.myapp.SuiviCredit.dto;

import com.myapp.SuiviCredit.dto.EcheanceDto;
import com.myapp.SuiviCredit.entities.Echeance;
import org.springframework.stereotype.Component;

@Component
public class EcheanceMapper {

    public EcheanceDto toDto(Echeance echeance) {
        EcheanceDto dto = new EcheanceDto();
        dto.setId(echeance.getId());
        dto.setDatePaiement(echeance.getDatePaiement());
        dto.setMontant(echeance.getMontant());
        dto.setPaye(echeance.isPaye());
        dto.setEnRetard(echeance.isEnRetard());
        return dto;
    }

    public Echeance toEntity(EcheanceDto dto) {
        Echeance echeance = new Echeance();
        echeance.setId(dto.getId());
        echeance.setDatePaiement(dto.getDatePaiement());
        echeance.setMontant(dto.getMontant());
        echeance.setPaye(dto.isPaye());
        echeance.setEnRetard(dto.isEnRetard());
        return echeance;
    }
}
