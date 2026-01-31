package com.bks.dto;

import com.bks.enums.PrioriteNotification;
import com.bks.enums.Role;
import com.bks.enums.TypeNotification;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class NotificationRequest {
    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    @NotBlank(message = "Le message est obligatoire")
    private String message;

    @NotNull(message = "Le type est obligatoire")
    private TypeNotification type;

    @NotNull(message = "La priorité est obligatoire")
    private PrioriteNotification priorite;

    private Long destinataireId;
    private Long hopitalId;
    private Role roleCible;
    private Boolean globale = false;
    private LocalDateTime dateExpiration;
    private String lienAction;
}