package Model;

public class Funcionario {
    
    private String nome;
    private String cpf;
    private String cargo;
    private Double salario;
    private String email;
    private String endereco;
    private String senha;

    public Funcionario(String nome, String cpf, String cargo, Double salario, String email, String endereco, String senha) {
        this.nome = nome;
        this.cpf = cpf;
        this.cargo = cargo;
        this.salario = salario;
        this.email = email;
        this.endereco = endereco;
        this.senha = senha;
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

    @Override
    public String toString() {
        return "Funcionario{" + "nome=" + nome + ", cpf=" + cpf + ", cargo=" + cargo + ", salario=" + salario + ", email=" + email + ", endereco=" + endereco + ", senha=" + senha + '}';
    }
    
    
}
