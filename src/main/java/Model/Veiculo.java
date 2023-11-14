package Model;

public class Veiculo {
    
    private String marca;
    private String modelo;
    private int anoabricacao;
    private String cor;
    private Double preco;
    private String placa;

    public Veiculo(String marca, String modelo, int anoabricacao, String cor, Double preco, String placa) {
        this.marca = marca;
        this.modelo = modelo;
        this.anoabricacao = anoabricacao;
        this.cor = cor;
        this.preco = preco;
        this.placa = placa;
    }

    public Veiculo() {
        
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnoabricacao() {
        return anoabricacao;
    }

    public String getCor() {
        return cor;
    }

    public Double getPreco() {
        return preco;
    }

    public String getPlaca() {
        return placa;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAnoabricacao(int anoabricacao) {
        this.anoabricacao = anoabricacao;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    @Override
    public String toString() {
        return marca + " " + modelo + " | Ano: " + anoabricacao + " | Cor: " + cor + " | Preco: " + preco + " | Placa: " + placa;
    }
    
    
}
