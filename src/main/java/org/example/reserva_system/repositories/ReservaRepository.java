package org.example.reserva_system.repositories;


import org.example.reserva_system.entities.reserva.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
}
