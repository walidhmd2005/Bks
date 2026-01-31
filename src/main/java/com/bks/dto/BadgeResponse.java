package com.bks.dto;

import com.bks.enums.NiveauBadge;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BadgeResponse {
    private Long id;
    private String nom;
    private String description;
    private NiveauBadge niveau;
    private String iconeUrl;
    private Integer nombreDonsRequis;
    private Integer pointsAttribues;
    private LocalDateTime dateObtention;
    private Boolean obtenu = false;
}