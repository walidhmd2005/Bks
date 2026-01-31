package com.bks.dto;

import com.bks.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AuthResponse {
    private String token;
    private String type = "Bearer";
    private Long id;
    private String email;
    private String nom;
    private String prenom;
    private Role role;
    private Long hopitalId;
    private String hopitalNom;
    private Boolean actif;

    public AuthResponse(String token, Long id, String email, String nom, String prenom,
                        Role role, Long hopitalId, String hopitalNom, Boolean actif) {
        this.token = token;
        this.type = "Bearer";
        this.id = id;
        this.email = email;
        this.nom = nom;
        this.prenom = prenom;
        this.role = role;
        this.hopitalId = hopitalId;
        this.hopitalNom = hopitalNom;
        this.actif = actif;
    }
}
