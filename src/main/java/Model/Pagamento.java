package Model;

public class Pagamento {

    private String data;
    private Double valor;
    private String tipo;
    private String nomeVeiculo;
    private String cpfCliente;

    public Pagamento(String data, Double valor, String tipo, String nomeVeiculo, String cpfCliente) {
        this.data = data;
        this.valor = valor;
        this.tipo = tipo;
        this.nomeVeiculo = nomeVeiculo;
        this.cpfCliente = cpfCliente;
    }

    public Pagamento() {
    }

    public String getData() {
        return data;
    }

    public Double getValor() {
        return valor;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNomeVeiculo() {
        return nomeVeiculo;
    }

    public String getCpfCliente() {
        return cpfCliente;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setNomeVeiculo(String nomeVeiculo) {
        this.nomeVeiculo = nomeVeiculo;
    }

    public void setCpfCliente(String cpfCliente) {
        this.cpfCliente = cpfCliente;
    }

    @Override
    public String toString() {
        return nomeVeiculo + " | " + data + " | " + valor + " | " + tipo + " | CPF Cliente: " + cpfCliente;
    }
}
