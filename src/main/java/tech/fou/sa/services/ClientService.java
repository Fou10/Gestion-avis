package tech.fou.sa.services;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import tech.fou.sa.entities.Client;
import tech.fou.sa.repository.ClientRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {
    private ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }
    public void creer(Client client) {
        Client clientDansBDD = this.clientRepository.findClientByEmail(client.getEmail());
        if(clientDansBDD == null) {
            this.clientRepository.save(client);
        }
    }

    public List<Client> rechercher() {
        return this.clientRepository.findAll();
    }

    public Client read(int id) {
        Optional<Client> optionalClient = this.clientRepository.findById(id);
        return optionalClient.orElseThrow(
                () -> new EntityNotFoundException("Aucun client n'existe avec cet id")
        );
    }

    public Client lireOuCreer(Client clientAcreer) {
        Client clientDansBDD = this.clientRepository.findClientByEmail(clientAcreer.getEmail());
        if(clientDansBDD == null) {
            clientDansBDD = this.clientRepository.save(clientAcreer);
        }
        return clientDansBDD;
    }

    public void modifier(int id, Client client) {
        Client clientBDD = this.read(id);
        if(clientBDD.getId() == client.getId()) {
        clientBDD.setEmail(client.getEmail());
        clientBDD.setTelephone(client.getTelephone());
        this.clientRepository.save(clientBDD);
        }
    }

}
