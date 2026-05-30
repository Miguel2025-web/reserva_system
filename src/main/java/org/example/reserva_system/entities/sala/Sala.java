package org.example.reserva_system.entities.sala;

import jakarta.persistence.*;


@Entity
@Table(name = "sala")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nome;
    private boolean possuiProjetor;
    private boolean disponivel;

        public Sala(int id, String nome,  boolean possuiProjetor, boolean disponivel) {
            this.id = id;
            this.nome = nome;
            this.possuiProjetor = possuiProjetor;
            this.disponivel = disponivel;
        }

    // CONSTRUTOR VAZIO OBRIGATÓRIO
    public Sala() {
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

    public boolean isPossuiProjetor() {
        return possuiProjetor;
    }

    public void setPossuiProjetor(boolean possuiProjetor) {
        this.possuiProjetor = possuiProjetor;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }


}
