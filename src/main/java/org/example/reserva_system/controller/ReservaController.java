
package org.example.reserva_system.controller;



import org.example.reserva_system.entities.reserva.Reserva;
import org.example.reserva_system.services.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/reservas")
public class ReservaController {

    @Autowired
    final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @PostMapping("/create")
    public ResponseEntity<Reserva> reserva(@RequestBody Reserva reserva){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(reservaService.criarReserva(reserva));
    }

    @GetMapping("/listReservations")
    public ResponseEntity<List<Reserva>> listReservation() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(reservaService.listarReservas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reserva> listReservationById(@PathVariable int id) {

        return ResponseEntity.status(HttpStatus.OK).body(reservaService.findReservaById(id));
    }

    @PatchMapping("/{id}/cancelReservation")
    public ResponseEntity<Reserva> cancelReserva(@PathVariable int id){

        return ResponseEntity.status(HttpStatus.OK).body(reservaService.cancelarReserva(id));
    }


}