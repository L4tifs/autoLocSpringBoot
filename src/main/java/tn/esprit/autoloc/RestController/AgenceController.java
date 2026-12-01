package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Domain.Agence;
import tn.esprit.autoloc.Services.IAgence;

import java.util.List;

@RestController
@Tag(name="gestionAgence")
@RequestMapping("/api/agences")
@AllArgsConstructor
public class AgenceController {

    private final IAgence agenceService;
    @Operation(description = "ajouter agence")
    @PostMapping
    public Agence addAgence(@RequestBody Agence agence) {
        return agenceService.addAgence(agence);
    }

    @PutMapping
    public Agence updateAgence(@RequestBody Agence agence) {
        return agenceService.updateAgence(agence);
    }

    @DeleteMapping("/{id}")
    public void deleteAgence(@PathVariable Long id) {
        agenceService.deleteAgence(id);
    }

    @GetMapping
    public List<Agence> getAllAgences() {
        return agenceService.getAllAgences();
    }

    @GetMapping("/{id}")
    public Agence getAgenceById(@PathVariable Long id) {
        return agenceService.getAgenceById(id);
    }

    // Scenario 4 : Rechercher les agences par ville
    @GetMapping("/ville/{ville}")
    public List<Agence> getAgencesByVille(@PathVariable String ville) {
        return agenceService.getAgencesByVille(ville);
    }

}