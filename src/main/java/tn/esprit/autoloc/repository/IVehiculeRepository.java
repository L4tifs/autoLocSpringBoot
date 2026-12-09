package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.Domain.CategorieVehicule;
import tn.esprit.autoloc.Domain.StatutVehicule;
import tn.esprit.autoloc.Domain.Vehicule;

import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByStatut(StatutVehicule statut);
    List<Vehicule> findByMarqueContaining(String marque);
    List<Vehicule> findByModeleStartingWith(String modele);

    // ===== Atelier JPQL =====

    // Afficher les vehicules appartenant a une agence donnee
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    // Compter le nombre de vehicules de chaque agence
    // Chaque ligne = [nomAgence, nombreVehicules]
    @Query("SELECT a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}