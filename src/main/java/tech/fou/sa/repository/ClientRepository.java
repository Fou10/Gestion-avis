package tech.fou.sa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.fou.sa.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Integer> {
    Client findClientByEmail(String email);

}
