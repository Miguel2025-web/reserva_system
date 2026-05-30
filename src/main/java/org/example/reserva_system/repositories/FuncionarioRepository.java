
package org.example.reserva_system.repositories;


import org.example.reserva_system.entities.funcionarios.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer> {


}
