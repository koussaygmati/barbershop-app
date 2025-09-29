package com.barbershop.backend.repository;

import com.barbershop.backend.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {
    List<Client> findByCity(String city);
}
