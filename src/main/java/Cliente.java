
public class Cliente {
    
    private String nome;
    private String Cpf;
    private String endereco;
    private String email;
    private String telefone;

    public Cliente(String nome, String Cpf, String endereco, String email, String telefone) {
        this.nome = nome;
        this.Cpf = Cpf;
        this.endereco = endereco;
        this.email = email;
        this.telefone = telefone;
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
