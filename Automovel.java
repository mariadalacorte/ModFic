package POO_modificadores;

public class Automovel {
	private String cor;
    private String modelo;
    private int velocidadeMax;

    // Construtor vazio
    public Automovel() {}

    // Getter e Setter de Cor
    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    // Getter e Setter de Modelo
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    // Getter e Setter de VelocidadeMax
    public int getVelocidadeMax() {
        return velocidadeMax;
    }

    public void setVelocidadeMax(int velocidadeMax) {
        this.velocidadeMax = velocidadeMax;
    }

    // Método para exibir informações do carro
    @Override
    public String toString() {
        return "Automovel {modelo='" + modelo + "', cor='" + cor + "', velocidadeMax=" + velocidadeMax + " km/h}";
    }
}
