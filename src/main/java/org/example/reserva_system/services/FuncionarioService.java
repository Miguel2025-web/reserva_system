
package org.example.reserva_system.services;


import org.example.reserva_system.entities.funcionarios.Funcionario;
import org.example.reserva_system.repositories.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FuncionarioService {

    FuncionarioRepository funcionarioRepository;

    public FuncionarioService(FuncionarioRepository funcionarioRepository) {
        this.funcionarioRepository = funcionarioRepository;
    }


    public Funcionario createFuncionario(Funcionario funcionario) {
        return funcionarioRepository.save(funcionario);
    }

    public Funcionario buscarFuncionarioById(int id){
        Optional<Funcionario> funcionario = funcionarioRepository.findById(id);

        if(funcionario.isEmpty()) {
            System.out.println("Funcionario não encontrada");
            return null;
        }

        return funcionario.get();
    }

    public List<Funcionario> listarFuncionarios(){

        List<Funcionario> funcionarios = funcionarioRepository.findAll();

        return funcionarios;
    }



}
