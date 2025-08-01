package com.myapp.SuiviCredit.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class EcheanceDto {
    private Long id;
    private LocalDate datePaiement;
    private Double montant;
    private boolean paye;
    private boolean enRetard;
}
