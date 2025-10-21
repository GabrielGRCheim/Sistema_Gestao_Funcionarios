package senai.gabriel.example.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import senai.gabriel.example.dto.FuncionarioRequestDTO;
import senai.gabriel.example.dto.FuncionarioResponseDTO;
import senai.gabriel.example.service.FuncionarioService;

@RestController
@RequestMapping("/api/funcionarios")
@CrossOrigin(origins = "*")
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;

    @PostMapping
    public FuncionarioResponseDTO cadastrar(@Valid @RequestBody FuncionarioRequestDTO dto) {
        return service.cadastrar(dto);
    }

    @GetMapping
    public List<FuncionarioResponseDTO> listar(
            @RequestParam Optional<String> cargo,
            @RequestParam Optional<Boolean> ativo) {
        return service.listar(cargo, ativo);
    }

    @PutMapping("/{id}")
    public FuncionarioResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody FuncionarioRequestDTO dto) {
        return service.atualizar(id, dto);
    }

    @PatchMapping("/{id}/inativar")
    public void inativar(@PathVariable Long id) {
        service.inativar(id);
    }
}