package com.bks.dto;

import com.bks.enums.GroupeSanguin;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CampagneRequest {
    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    @NotBlank(message = "La description est obligatoire")
    private String description;

    private Long hopitalId;

    @NotBlank(message = "La ville est obligatoire")
    private String ville;

    @NotBlank(message = "La région est obligatoire")
    private String region;

    @NotNull(message = "La date de début est obligatoire")
    private LocalDateTime dateDebut;

    @NotNull(message = "La date de fin est obligatoire")
    private LocalDateTime dateFin;

    @Min(value = 10, message = "Objectif minimum : 10 donneurs")
    private Integer objectifDonneurs;

    private GroupeSanguin groupeSanguinCible;
    private Boolean nationale = false;
    private String lieuCollecte;
    private String contactInfo;
    private String imageUrl;
}