package tn.esprit.autoloc.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientRequestDto {
    @NotBlank (message = "le nom est obl")
    private String nom;
    @NotBlank (message = "le prrenom doit etre oblig")
    private String prenom;
    private String email;

    private String telephone;


}
