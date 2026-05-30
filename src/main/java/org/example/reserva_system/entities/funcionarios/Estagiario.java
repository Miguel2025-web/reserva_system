
package org.example.reserva_system.entities.funcionarios;

import jakarta.persistence.Entity;
import org.example.reserva_system.entities.sala.Sala;

@Entity
public class Estagiario extends Funcionario {

    public Estagiario(int id, String nome, String email, int reservasAtivas) {

        super(id, nome, email, reservasAtivas);
    }

    @Override
    public boolean podeReservar(Sala sala) {
        if (getReservasAtivas() >= 1) {
            return false;
        }
        return true;
    }

}
