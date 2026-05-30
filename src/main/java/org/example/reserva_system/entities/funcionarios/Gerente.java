package org.example.reserva_system.entities.funcionarios;

import jakarta.persistence.Entity;
import org.example.reserva_system.entities.sala.Sala;

@Entity
public class Gerente extends Funcionario{


    public Gerente(int id, String nome, String email, int reservasAtivas){

        super(id, nome, email, reservasAtivas);
    }


    @Override
    public boolean podeReservar(Sala sala){
        return true;
    }


}
