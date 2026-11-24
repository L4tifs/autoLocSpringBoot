package tn.esprit.autoloc.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Dto.ClientRequestDto;
import tn.esprit.autoloc.Dto.ClientResponseDto;
import tn.esprit.autoloc.repository.IClientRepository;
import tn.esprit.autoloc.Domain.Client;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class ClientServiceImpl implements IClient {

    private final IClientRepository clientRepository;
    private  final IClientMapper clientMapper;
    @Override
    public Client updateClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public Client addClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public Client getClientById(Long id) {
        return clientRepository.findById(id).orElse(null);
    }
    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto dto) {
        Client client = new Client();
        client.setNom(dto.getNom());
        client.setPrenom(dto.getPrenom());
        client.setEmail(dto.getEmail());
        client.setTelephone(dto.getTelephone());
        client.setDateInscription(LocalDate.now());

        Client saved = clientRepository.save(client);   // <-- on récupère l'objet sauvegardé

        ClientResponseDto response = new ClientResponseDto();
        response.setId(saved.getIdClient());                  // <-- id depuis "saved", pas depuis "client" ni "dto"
        response.setNom(saved.getNom());
        response.setPrenom(saved.getPrenom());
        response.setTelephone(saved.getTelephone());
        return response;
    }

    @Override
    public ClientResponseDto consulterClient(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));

        return clientMapper.toResponseDto(client);
    }

}