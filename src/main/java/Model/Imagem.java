package Model;

public class Imagem {
    
    private byte[] imagemByte;

    public Imagem(byte[] imagemByte) {
        this.imagemByte = imagemByte;
    }

    public byte[] getImagemByte() {
        return imagemByte;
    }

    public void setImagemByte(byte[] imagemByte) {
        this.imagemByte = imagemByte;
    }
}
