package tn.esprit.autoloc.RestController;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Dto.ClientRequestDto;
import tn.esprit.autoloc.Dto.ClientResponseDto;
import tn.esprit.autoloc.Services.IClient;
import tn.esprit.autoloc.Domain.Client;

@RestController
@Tag(name = "gestion client")
@RequestMapping("/api/clients")
public class ClientController {

    private final IClient clientService;

    public ClientController(IClient iClient) {
        clientService = iClient;
    }

    @Operation(description = "ajouter Client")
    @PostMapping
    public ClientResponseDto ajouterClient(@Valid @RequestBody ClientRequestDto dto) {
        return clientService.ajouterClient(dto);
    }

    @Operation(description = "modifier Client")
    @PutMapping
    public Client updateClient(@RequestBody Client client) {
        return clientService.updateClient(client);
    }

    @Operation(description = "supprimer Client")
    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
    }

    @Operation(description = "lister les clients")
    @GetMapping
    public List<Client> getAllClients() {
        return clientService.getAllClients();
    }

    @Operation(description = "consulter Client par id")
    @GetMapping("/{id}")
    public ClientResponseDto consulterClient(@PathVariable Long id) {
        return clientService.consulterClient(id);
    }

}