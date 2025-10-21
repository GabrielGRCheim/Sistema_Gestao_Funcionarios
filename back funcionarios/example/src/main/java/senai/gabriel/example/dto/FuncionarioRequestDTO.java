package senai.gabriel.example.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record FuncionarioRequestDTO(

        @NotBlank(message = "O nome é obrigatório") String nome,

        @Email(message = "E-mail inválido") @NotBlank(message = "O e-mail é obrigatório") String email,

        @NotBlank(message = "O cargo é obrigatório") String cargo,

        @DecimalMin(value = "0.01", message = "O salário deve ser maior que zero") BigDecimal salario,

        @NotNull(message = "A data de admissão é obrigatória") LocalDate dataAdmissao) {
}
