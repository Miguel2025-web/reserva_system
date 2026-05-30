
package org.example.reserva_system.entities.reserva;

import jakarta.persistence.*;
import org.example.reserva_system.entities.funcionarios.Funcionario;
import org.example.reserva_system.entities.sala.Sala;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "reserva")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class Reserva {
    public enum StatusReserva {
        ATIVA,
        CANCELADA,
        FINALIZADA
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "funcionario_id")
    private Funcionario funcionario;

    @ManyToOne
    @JoinColumn(name = "sala_id")
    private Sala sala;

    private LocalDateTime dataHoraInicio;

    private LocalDateTime dataHoraFim;

    @Enumerated(EnumType.STRING)
    private StatusReserva status;

    // CONSTRUTOR VAZIO OBRIGATÓRIO
    public Reserva() {
    }

    public Reserva(
            Funcionario funcionario,
            Sala sala,
            LocalDateTime dataHoraInicio,
            LocalDateTime dataHoraFim,
            StatusReserva status
    ) {
        this.funcionario = funcionario;
        this.sala = sala;
        this.dataHoraInicio = dataHoraInicio;
        this.dataHoraFim = dataHoraFim;
        this.status = status;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public LocalDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public void setDataHoraInicio(LocalDateTime dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

    public LocalDateTime getDataHoraFim() {
        return dataHoraFim;
    }

    public void setDataHoraFim(LocalDateTime dataHoraFim) {
        this.dataHoraFim = dataHoraFim;
    }

    public StatusReserva getStatus() {
        return status;
    }

    public void setStatus(StatusReserva status) {
        this.status = status;
    }




}
