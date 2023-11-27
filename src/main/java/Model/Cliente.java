package Model;

import javax.swing.Icon;

public class Cliente {

    private String nome;
    private String Cpf;
    private String endereco;
    private String email;
    private String telefone;
    private String senha;
    private Icon foto;

    public Cliente(String nome, String Cpf, String endereco, String email, String telefone, String senha, Icon foto) {
        this.nome = nome;
        this.Cpf = Cpf;
        this.endereco = endereco;
        this.email = email;
        this.telefone = telefone;
        this.senha = senha;
        this.foto = foto;
    }

    public Icon getFoto() {
        return foto;
    }

    public void setFoto(Icon foto) {
        this.foto = foto;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return Cpf;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String Cpf) {
        this.Cpf = Cpf;
    }

    @Override
    public String toString() {
        return "Cliente: " + nome + " | Cpf: " + Cpf + " | endereco: " + endereco + " | email: " + email + " | telefone: " + telefone;
    }
}
