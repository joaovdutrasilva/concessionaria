package Model;

public class Funcionario {
    
    private String nome;
    private String cpf;
    private String cargo;
    private Double salario;
    private String email;
    private String endereco;
    private String senha;
    private String telefone;

    public Funcionario(String nome, String cpf, String cargo, Double salario, String email, String endereco, String senha, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.cargo = cargo;
        this.salario = salario;
        this.email = email;
        this.endereco = endereco;
        this.senha = senha;
        this.telefone = telefone;
    }

    public Funcionario() {
        
    }

    public String getEmail() {
        return email;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getSenha() {
        return senha;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getCargo() {
        return cargo;
    }

    public Double getSalario() {
        return salario;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    

    @Override
    public String toString() {
        return nome + " | " + email + " | " + cargo;
    }
    
    
}
