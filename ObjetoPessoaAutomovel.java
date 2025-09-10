package POO_modificadores;

import java.util.Scanner;

public class ObjetoPessoaAutomovel {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		//cria o objeto
		Pessoa pessoa = new Pessoa();
		
		String cor, modelo;
		int velocidadeMax;
		
		System.out.println("Informe a cor do carro: ");
		cor = ler.next();
		
		System.out.println("Informe o modeo do carro: ");
		modelo = ler.next();
		
		System.out.println("Informe a velocidade: ");
		velocidadeMax = ler.nextInt();
		
		// Compra do carro
        pessoa.compraCarro(cor, modelo, velocidadeMax);
        

        // Exibindo dados
        System.out.println("--- Dados da Pessoa ---");
        System.out.println("Nome: " + pessoa.getNome());
        System.out.println("Idade: " + pessoa.getIdade());
        System.out.println("Profissão: " + pessoa.getProfissao());
        System.out.println("Carro: " + pessoa.getAutomovel());

        ler.close();
    }
}
