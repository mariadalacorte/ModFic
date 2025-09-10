package POO_modificadores;

public class Pessoa {
	private String nome;
    private int idade;
    private String profissao;
    private Automovel automovel;

    // Método para comprar um carro
    public void compraCarro(String cor, String modelo, int velocidadeMax) {
        automovel = new Automovel();
        automovel.setCor(cor);
        automovel.setModelo(modelo);
        automovel.setVelocidadeMax(velocidadeMax);
    }

    // Getter e Setter de Automovel
    public Automovel getAutomovel() {
        return automovel;
    }

    public void setAutomovel(Automovel automovel) {
        this.automovel = automovel;
    }

    // Getter e Setter de Nome
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // Getter e Setter de Idade
    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    // Getter e Setter de Profissão
    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }
}
