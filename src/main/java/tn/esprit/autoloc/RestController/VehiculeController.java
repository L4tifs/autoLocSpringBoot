package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Domain.Vehicule;
import tn.esprit.autoloc.Services.IVehicule;

import java.util.List;
import tn.esprit.autoloc.Domain.CategorieVehicule;
import tn.esprit.autoloc.Domain.StatutVehicule;

@Tag(name="gestion Vehicule")

@RestController
@RequestMapping("/api/vehicules")
@AllArgsConstructor
public class VehiculeController {

    private final IVehicule vehiculeService;
    @Operation(description = "ajouter Vehicule")

    @PostMapping
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @PutMapping
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @DeleteMapping("/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @GetMapping
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.getAllVehicules();
    }

    @GetMapping("/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }
    @PutMapping("/affecter/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {

        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // Scenario 1 : Rechercher les vehicules par marque exacte
    @GetMapping("/marque/{marque}")
    public List<Vehicule> getVehiculesByMarque(@PathVariable String marque) {
        return vehiculeService.getVehiculesByMarque(marque);
    }

    // Scenario 2 : Rechercher les vehicules par categorie
    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> getVehiculesByCategorie(
            @PathVariable CategorieVehicule categorie) {
        return vehiculeService.getVehiculesByCategorie(categorie);
    }

    // Scenario 3 : Rechercher les vehicules par statut
    @GetMapping("/statut/{statut}")
    public List<Vehicule> getVehiculesByStatut(
            @PathVariable StatutVehicule statut) {
        return vehiculeService.getVehiculesByStatut(statut);
    }

    // Scenario 5 : Rechercher les vehicules dont la marque contient un texte
    @GetMapping("/marque/contient/{marque}")
    public List<Vehicule> getVehiculesByMarqueContaining(
            @PathVariable String marque) {
        return vehiculeService.getVehiculesByMarqueContaining(marque);
    }

    // Scenario 6 : Rechercher les vehicules dont le modele commence par un texte
    @GetMapping("/modele/commence-par/{modele}")
    public List<Vehicule> getVehiculesByModeleStartingWith(
            @PathVariable String modele) {
        return vehiculeService.getVehiculesByModeleStartingWith(modele);
    }

    // ===== Atelier JPQL =====

    @Operation(description = "Afficher les vehicules d'une agence donnee")
    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @Operation(description = "Compter le nombre de vehicules de chaque agence")
    @GetMapping("/count-par-agence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }

}