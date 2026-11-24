package tn.esprit.autoloc.Domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idClient;

    @Column(nullable = false, length = 50)
    private String nom;

    @Column(nullable = false, length = 50)
    private String prenom;

    @Column()
    private String email;

    @Column()
    private String telephone;

    @Column()
    private String numPermis;

    @Column()
    private LocalDate dateInscription;

    @ToString.Exclude
    @OneToMany(mappedBy = "client")
    @JsonIgnore
    private Set<Reservation> reservation;
}