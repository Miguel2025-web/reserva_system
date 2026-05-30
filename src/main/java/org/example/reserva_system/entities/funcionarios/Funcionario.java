
package org.example.reserva_system.entities.funcionarios;

import jakarta.persistence.*;
import org.example.reserva_system.entities.sala.Sala;

@Entity
@Table(name = "funcionario")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nome;

    private String email;

    private int reservasAtivas;


    public Funcionario(int id, String nome, String email, int reservasAtivas) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.reservasAtivas = reservasAtivas;
    }

    // CONSTRUTOR VAZIO OBRIGATÓRIO
    public Funcionario() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getReservasAtivas() {
        return reservasAtivas;
    }

    public void setReservasAtivas(int reservasAtivas) {
        this.reservasAtivas = reservasAtivas;
    }


    public abstract boolean podeReservar(Sala sala);


}
