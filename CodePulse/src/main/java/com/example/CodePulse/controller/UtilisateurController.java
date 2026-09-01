package com.example.CodePulse.controller;
import com.example.CodePulse.dto.CreateUserByResponsableRequest;
import com.example.CodePulse.dto.UserDto;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.enums.Role;
import com.example.CodePulse.repository.UtilisateurRepository;
import com.example.CodePulse.service.UtilisateurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurService service;
    private final UtilisateurRepository utilisateurRepository;

//    @GetMapping
//    public List<UserDto> getAll() {
//        return service.findAll();
//    }

    @GetMapping
    public Page<UserDto> getAll(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(required = false)
            String search,

            @RequestParam(required = false)
            Role role,

            @RequestParam(required = false)
            Boolean actif


    ){

        return service.findAll(
                page -1,
                size,
                search,
                role,
                actif
        );

    }

    @GetMapping("/{id}")
    public UserDto getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public UserDto update(
            @PathVariable Long id,
            @RequestBody UserDto dto) {

        return service.update(id, dto);
    }

//    @DeleteMapping("/{id}")
//
//    public void delete(@PathVariable Long id) {
//
//        service.delete(id);
//
//    }

//    @PreAuthorize("hasRole('RESPONSABLE')")
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> delete(@PathVariable Long id) {
//
//        service.delete(id);
//
//        return ResponseEntity.noContent().build();
//    }


    @GetMapping("/candidats")
    public Page<UserDto> getCandidats(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search

    ) {

        return service.getCandidats(
                page - 1,
                size,
                search
        );

    }
    @GetMapping("/me")
    public UserDto getCurrentUser() {

        return service.getCurrentUser();

    }

    @PostMapping("/responsable")
    @PreAuthorize("hasRole('RESPONSABLE')")
    public ResponseEntity<UserDto> createByResponsable(
            @Valid @RequestBody CreateUserByResponsableRequest request
    ) {

        Utilisateur utilisateur =
                service.createUserByResponsable(
                        request.getNom(),
                        request.getPrenom(),
                        request.getEmail(),
                        request.getRole()
                );

        return ResponseEntity.ok(
                service.findById(
                        utilisateur.getId()
                )
        );
    }


//    @PatchMapping("/{id}/activation")
//    @PreAuthorize("hasRole('RESPONSABLE')")
//    public ResponseEntity<Void> toggleActivation(
//            @PathVariable Long id
//    ) {
//
//        service.toggleActivation(id);
//
//        return ResponseEntity.ok().build();
//    }

//    public void toggleActivation(Long id) {
//
//        Utilisateur utilisateur =
//
//                utilisateurRepository.findById(id)
//
//                        .orElseThrow(() ->
//
//                                new RuntimeException(
//
//                                        "Utilisateur introuvable"
//
//                                )
//
//                        );
//
//        if (utilisateur.getRole() == Role.RESPONSABLE) {
//
//            throw new RuntimeException(
//
//                    "Impossible de modifier l'activation du responsable."
//
//            );
//
//        }
//
//        if (Boolean.TRUE.equals(utilisateur.getArchived())) {
//
//            throw new RuntimeException(
//
//                    "Impossible de modifier un utilisateur archivé."
//
//            );
//
//        }
//
//        utilisateur.setActif(
//
//                !Boolean.TRUE.equals(
//
//                        utilisateur.getActif()
//
//                )
//
//        );
//
//        utilisateurRepository.save(utilisateur);
//
//    }

    @PatchMapping("/{id}/activation")
    @PreAuthorize("hasRole('RESPONSABLE')")
    public ResponseEntity<Void> toggleActivation(
            @PathVariable("id") Long id
    ) {

        service.toggleActivation(id);

        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/archive")
    @PreAuthorize("hasRole('RESPONSABLE')")
    @Transactional
    public ResponseEntity<Void> archive(@PathVariable Long id) {

        service.archive(id);

        return ResponseEntity.noContent().build();
    }


    @GetMapping("/archives")
    @PreAuthorize("hasRole('RESPONSABLE')")
    public Page<UserDto> getArchivedUsers(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size,

            @RequestParam(required = false) String search,

            @RequestParam(required = false) Role role

    ) {

        return service.findArchived(
                page - 1,
                size,
                search,
                role
        );
    }

    @PatchMapping("/{id}/restore")
    @PreAuthorize("hasRole('RESPONSABLE')")
    public ResponseEntity<Void> restoreUser(
            @PathVariable Long id
    ) {

        service.restore(id);

        return ResponseEntity.noContent().build();
    }
}