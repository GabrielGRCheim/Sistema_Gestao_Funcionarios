package senai.gabriel.example.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.hibernate.validator.constraints.UniqueElements;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome é obrigatorio")
    private String nome;

    @Email(message = "O e-mail deve ser válido")
    @NotBlank(message = "O e-mail é obrigatório")
    private String email;

    @NotBlank(message = "O cargo é obrigatório")
    private String cargo;

    @DecimalMin(value = "0.01", message = "O salário deve ser maior que zero")
    @Digits(integer = 10, fraction = 2)
    private BigDecimal salario;

    @NotNull(message = "A data de admissão é obrigatória")
    private LocalDate DataAdimissao;

    private boolean ativo = true;

    public Funcionario(long id, String nome, @UniqueElements String email, String cargo, BigDecimal salario,
            LocalDate DataAdimissao, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cargo = cargo;
        this.salario = salario;
        this.DataAdimissao = DataAdimissao;
        this.ativo = ativo;
    }

    public Funcionario() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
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

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public LocalDate getDataAdimissao() {
        return DataAdimissao;
    }

    public void setDataAdimissao(LocalDate dataAdimissao) {
        this.DataAdimissao = dataAdimissao;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

}
