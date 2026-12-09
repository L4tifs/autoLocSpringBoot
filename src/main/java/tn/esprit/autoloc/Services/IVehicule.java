
package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Domain.Vehicule;
import tn.esprit.autoloc.Domain.CategorieVehicule;
import tn.esprit.autoloc.Domain.StatutVehicule;

import java.util.List;

public interface IVehicule {

    Vehicule addVehicule(Vehicule vehicule);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule getVehiculeById(Long id);

    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // Scénario 1 : Recherche par marque exacte
    List<Vehicule> getVehiculesByMarque(String marque);

    // Scénario 2 : Recherche par catégorie
    List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie);

    // Scénario 3 : Recherche par statut
    List<Vehicule> getVehiculesByStatut(StatutVehicule statut);

    // Scénario 5 : Recherche par marque contenant un texte
    List<Vehicule> getVehiculesByMarqueContaining(String marque);

    // Scénario 6 : Recherche par modèle commençant par un texte
    List<Vehicule> getVehiculesByModeleStartingWith(String modele);

    // ===== Atelier JPQL =====
    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();
}
