
package org.example.reserva_system.controller;


import org.example.reserva_system.entities.funcionarios.Funcionario;
import org.example.reserva_system.services.FuncionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    @Autowired
    private final FuncionarioService funcionarioService;

    public FuncionarioController(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }

    @PostMapping("/create")
    public ResponseEntity<Funcionario> criarFuncionario(@RequestBody Funcionario funcionario) {

        return ResponseEntity.status(HttpStatus.CREATED).body(funcionarioService.createFuncionario(funcionario));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Funcionario> buscarFuncionarioById(@PathVariable int id) {

        return ResponseEntity.status(HttpStatus.OK).body(funcionarioService.buscarFuncionarioById(id));
    }

    @GetMapping("/listarFuncionarios")
    public ResponseEntity<List<Funcionario>> listarFuncionarios(){

        return ResponseEntity.status(HttpStatus.OK).body(funcionarioService.listarFuncionarios());
    }


}
