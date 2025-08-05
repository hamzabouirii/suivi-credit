package com.myapp.SuiviCredit.entities;

import com.myapp.SuiviCredit.enumeration.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;

    @Column(unique = true)
    private String email;

    // Client.java (ou User.java si Client hérite de User)
    @Column(unique = true)
    private String username;



    @Enumerated(EnumType.STRING)
    private Role role;

    private boolean actif; // valable pour Client et Agent uniquement

}
