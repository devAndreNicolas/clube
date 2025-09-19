package clube.model;

import java.time.LocalDate;
import java.util.Objects;

public class Dependente {
    private String id;
    private String associadoId; // FK para Associado
    private String nome;
    private LocalDate dataNascimento;
    private String cpf;
    private String rg;
    private String endereco;
    private String telefone;
    private String email;

    public Dependente() {}

    public Dependente(String associadoId, String nome, LocalDate dataNascimento, String cpf,
                      String rg, String endereco, String telefone, String email) {
        this.associadoId = associadoId;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
        this.rg = rg;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
    }
    // equals e hashCode com base no id

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Dependente)) return false;
        Dependente dependente = (Dependente) o;
        return Objects.equals(id, dependente.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getAssociadoId() {
        return associadoId;
    }
    public void setAssociadoId(String associadoId) {
        this.associadoId = associadoId;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }
    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getRg() {
        return rg;
    }
    public void setRg(String rg) {
        this.rg = rg;
    }

    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}