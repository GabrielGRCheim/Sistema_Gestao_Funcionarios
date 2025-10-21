package senai.gabriel.example.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import senai.gabriel.example.model.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
    Optional<Funcionario> findByEmailIgnoreCase(String email);
}
