package org.example.reserva_system.services;


import org.example.reserva_system.entities.funcionarios.Funcionario;
import org.example.reserva_system.entities.reserva.Reserva;
import org.example.reserva_system.entities.sala.Sala;
import org.example.reserva_system.repositories.FuncionarioRepository;
import org.example.reserva_system.repositories.ReservaRepository;
import org.example.reserva_system.repositories.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {

    //Injetando as dependencias
    private final ReservaRepository reservaRepository;
    private final SalaRepository salaRepository;
    private final FuncionarioRepository funcionarioRepository;


    //Contructor
    public ReservaService(
            ReservaRepository reservaRepository, SalaRepository salaRepository,  FuncionarioRepository funcionarioRepository ) {
        this.reservaRepository = reservaRepository;
        this.salaRepository = salaRepository;
        this.funcionarioRepository = funcionarioRepository;
    }


    public Reserva criarReserva(Reserva reserva) {
        Optional <Sala> salaOptional = salaRepository.findById(reserva.getSala().getId());
        if(salaOptional.isEmpty()) {
            throw new RuntimeException("Sala não encontrada");
        }

        Sala sala = salaOptional.get();

        if(!sala.isDisponivel()){
            throw new RuntimeException("A sala não está disponivel");
        }

        Optional<Funcionario> funcionarioOptional = funcionarioRepository.findById(reserva.getFuncionario().getId());

        Funcionario funcionario = funcionarioOptional.get();


        if(!funcionario.podeReservar(sala)){
            throw new RuntimeException("Sala não disponivel para o seu acesso");
        }

        reserva.setStatus(
                Reserva.StatusReserva.ATIVA
        );
        funcionario.setReservasAtivas(funcionario.getReservasAtivas() + 1);

        funcionarioRepository.save(funcionario);
        reservaRepository.save(reserva);
        salaRepository.save(sala);

        return reserva;
    }

    public Reserva cancelarReserva(int id) {

        Optional<Reserva> reservaOptional =
                reservaRepository.findById(id);

        if(reservaOptional.isEmpty()) {
            throw new RuntimeException("Reserva não encontrada");
        }

        Reserva reserva = reservaOptional.get();
        Optional <Sala> salaOptional = salaRepository.findById(reserva.getSala().getId());

        Sala sala = salaOptional.get();


        reserva.setStatus(
                Reserva.StatusReserva.CANCELADA
        );

        sala.setDisponivel(true);

        salaRepository.save(sala);
        reservaRepository.save(reserva);

        return reserva;
    }

    public List<Reserva> listarReservas() {

        List<Reserva> reservas =
                reservaRepository.findAll();

        return reservas;
    }


    public Reserva findReservaById(int id) {
        Optional<Reserva> reserva =
                reservaRepository.findById(id);
        if(reserva.isEmpty()) {
            throw new RuntimeException("Sala não encontrada");
        }

        return reserva.get();
    }


}