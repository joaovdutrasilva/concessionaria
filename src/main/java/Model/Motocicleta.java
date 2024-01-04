
package Model;


public class Motocicleta {
    
    private String marca;
    private String modelo;
    private int anoabricacao;
    private String cor;
    private Double preco;

    public Motocicleta(String marca, String modelo, int anoabricacao, String cor, Double preco) {
        this.marca = marca;
        this.modelo = modelo;
        this.anoabricacao = anoabricacao;
        this.cor = cor;
        this.preco = preco;
    }

    public Motocicleta() {
        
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

    @Override
    public String toString() {
        return marca + " " + modelo + " | Ano: " + anoabricacao + " | Cor: " + cor;
    }
    
    
}
