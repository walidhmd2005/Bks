package com.bks.controller;

import com.bks.dto.*;
import com.bks.enums.StatutHopital;
import com.bks.model.*;
import com.bks.service.*;
import com.bks.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/superadmin")
@PreAuthorize("hasRole('SUPER_ADMIN')")
@CrossOrigin(origins = "*")
public class SuperAdminController {

    @Autowired
    private SuperAdminService superAdminService;

    @Autowired
    private HopitalRepository hopitalRepository;

    @Autowired
    private DashboardService dashboardService;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private CampagneService campagneService;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    // ===== GESTION HÔPITAUX =====

    @PostMapping("/hopitaux")
    public ResponseEntity<HopitalResponse> creerHopital(@Valid @RequestBody HopitalRequest request) {
        Hopital hopital = new Hopital();
        hopital.setNom(request.getNom());
        hopital.setAdresse(request.getAdresse());
        hopital.setVille(request.getVille());
        hopital.setRegion(request.getRegion());
        hopital.setTelephone(request.getTelephone());
        hopital.setEmail(request.getEmail());
        hopital.setCapaciteStockage(request.getCapaciteStockage());
        hopital.setDescription(request.getDescription());
        hopital.setStatut(StatutHopital.EN_ATTENTE);

        hopital = hopitalRepository.save(hopital);

        HopitalResponse response = new HopitalResponse();
        response.setId(hopital.getId());
        response.setNom(hopital.getNom());
        response.setStatut(hopital.getStatut());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/hopitaux")
    public ResponseEntity<List<Hopital>> getTousHopitaux() {
        return ResponseEntity.ok(hopitalRepository.findAll());
    }

    @GetMapping("/hopitaux/en-attente")
    public ResponseEntity<List<HopitalResponse>> getHopitauxEnAttente() {
        return ResponseEntity.ok(superAdminService.getHopitauxEnAttente());
    }

    @PutMapping("/hopitaux/{id}/valider")
    public ResponseEntity<HopitalResponse> validerHopital(
            @PathVariable Long id,
            Authentication auth) {
        String email = auth.getName();
        Utilisateur admin = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        return ResponseEntity.ok(superAdminService.validerHopital(id, admin.getId()));
    }

    @PutMapping("/hopitaux/{id}/suspendre")
    public ResponseEntity<HopitalResponse> suspendreHopital(
            @PathVariable Long id,
            Authentication auth) {
        String email = auth.getName();
        Utilisateur admin = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        return ResponseEntity.ok(superAdminService.suspendreHopital(id, admin.getId()));
    }

    // ===== STATISTIQUES GLOBALES =====

    @GetMapping("/stats")
    public ResponseEntity<StatistiquesGlobales> getStatistiquesGlobales() {
        return ResponseEntity.ok(superAdminService.getStatistiquesGlobales());
    }

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardAnalytics> getDashboard() {
        return ResponseEntity.ok(dashboardService.getDashboardSuperAdmin());
    }

    // ===== NOTIFICATIONS GLOBALES =====

    @PostMapping("/notifications/globale")
    public ResponseEntity<String> envoyerNotificationGlobale(
            @Valid @RequestBody NotificationRequest request) {
        notificationService.envoyerNotificationGlobale(
                request.getTitre(),
                request.getMessage(),
                request.getType(),
                request.getPriorite()
        );
        return ResponseEntity.ok("Notification globale envoyée");
    }

    // ===== CAMPAGNES NATIONALES =====

    @PostMapping("/campagnes")
    public ResponseEntity<CampagneResponse> creerCampagneNationale(
            @Valid @RequestBody CampagneRequest request,
            Authentication auth) {
        String email = auth.getName();
        Utilisateur admin = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        request.setNationale(true);
        return ResponseEntity.ok(campagneService.creerCampagne(admin.getId(), request));
    }

    @GetMapping("/campagnes/nationales")
    public ResponseEntity<List<CampagneResponse>> getCampagnesNationales() {
        return ResponseEntity.ok(campagneService.getCampagnesNationales());
    }
}