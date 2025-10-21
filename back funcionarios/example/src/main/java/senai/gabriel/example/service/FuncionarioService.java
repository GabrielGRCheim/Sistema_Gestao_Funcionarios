package senai.gabriel.example.service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import senai.gabriel.example.dto.FuncionarioRequestDTO;
import senai.gabriel.example.dto.FuncionarioResponseDTO;
import senai.gabriel.example.model.Funcionario;
import senai.gabriel.example.repository.FuncionarioRepository;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    public FuncionarioResponseDTO cadastrar(FuncionarioRequestDTO dto) {
        String email = dto.email().trim().toLowerCase();

        // validações que não são cobertas apenas por annotations
        if (dto.dataAdmissao().isAfter(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A data de admissão não pode ser futura");
        }

        Optional<Funcionario> existenteOpt = repository.findByEmailIgnoreCase(email);
        if (existenteOpt.isPresent()) {
            Funcionario existente = existenteOpt.get();
            if (Boolean.TRUE.equals(existente.isAtivo())) {
                // já existe ativo -> conflito 409
                throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado");
            } else {
                // reativar: atualizar dados e setar ativo = true
                existente.setNome(dto.nome().trim());
                existente.setCargo(dto.cargo().trim());
                existente.setSalario(dto.salario());
                existente.setDataAdimissao(dto.dataAdmissao());
                existente.setAtivo(true);
                repository.save(existente);
                return toResponseDTO(existente);
            }
        }

        // novo cadastro
        Funcionario novo = new Funcionario();
        novo.setNome(dto.nome().trim());
        novo.setEmail(email); // salvo em lowercase
        novo.setCargo(dto.cargo().trim());
        novo.setSalario(dto.salario());
        novo.setDataAdimissao(dto.dataAdmissao());
        novo.setAtivo(true);

        repository.save(novo);
        return toResponseDTO(novo);
    }

    public FuncionarioResponseDTO atualizar(Long id, FuncionarioRequestDTO dto) {
        Funcionario funcionario = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Funcionário não encontrado"));

        if (!Boolean.TRUE.equals(funcionario.isAtivo())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Somente funcionários ativos podem ser editados");
        }

        if (dto.salario().compareTo(funcionario.getSalario()) < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O salário não pode ser reduzido");
        }

        String novoEmail = dto.email().trim().toLowerCase();
        if (!novoEmail.equalsIgnoreCase(funcionario.getEmail())) {
            Optional<Funcionario> outro = repository.findByEmailIgnoreCase(novoEmail);
            if (outro.isPresent() && outro.get().getId() == id && Boolean.TRUE.equals(outro.get().isAtivo())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "O e-mail informado já pertence a outro funcionário ativo");
            }
            funcionario.setEmail(novoEmail);
        }

        if (dto.dataAdmissao().isAfter(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A data de admissão não pode ser futura");
        }

        funcionario.setNome(dto.nome().trim());
        funcionario.setCargo(dto.cargo().trim());
        funcionario.setSalario(dto.salario());
        funcionario.setDataAdimissao(dto.dataAdmissao());

        repository.save(funcionario);
        return toResponseDTO(funcionario);
    }

    public List<FuncionarioResponseDTO> listar(Optional<String> cargoOpt, Optional<Boolean> ativoOpt) {
        List<Funcionario> todos = repository.findAll();

        return todos.stream()
                .filter(f -> cargoOpt.map(c -> f.getCargo().equalsIgnoreCase(c.trim())).orElse(true))
                .filter(f -> ativoOpt.map(a -> Boolean.valueOf(a).equals(f.isAtivo())).orElse(true))
                .sorted(Comparator.comparing(f -> f.getNome().toLowerCase()))
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public void inativar(Long id) {
        Funcionario funcionario = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Funcionário não encontrado"));

        funcionario.setAtivo(false);
        repository.save(funcionario);
    }

    private FuncionarioResponseDTO toResponseDTO(Funcionario f) {
        return new FuncionarioResponseDTO(
                f.getId(),
                f.getNome(),
                f.getEmail(),
                f.getCargo(),
                f.getSalario(),
                f.getDataAdimissao(),
                f.isAtivo());
    }
}
