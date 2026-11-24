package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Domain.Client;
import tn.esprit.autoloc.Dto.ClientRequestDto;
import tn.esprit.autoloc.Dto.ClientResponseDto;

import java.util.List;

public interface IClient {

    Client updateClient(Client client);

    void deleteClient(Long id);

    Client addClient(Client client);

    List<Client> getAllClients();

    Client getClientById(Long id);
    ClientResponseDto ajouterClient(ClientRequestDto dto);

    ClientResponseDto consulterClient(Long id);
}