package org.example.reserva_system.repositories;

import org.example.reserva_system.entities.sala.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalaRepository extends JpaRepository<Sala, Integer> {


}
