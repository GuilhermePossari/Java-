import java.util.Scanner;

public class Carro implements Veiculo{
	protected String modelo;
	protected String placa;
	protected double nivelCombustivel;
	protected double consumoCombustivel;

	/*public Carro(String modelo, String placa, double nivelCombustivel, double consumoCombustivel){
		this.modelo = modelo;
		this.placa = placa;
		this.nivelCombustivel = nivelCombustivel;
		this.consumoCombustivel = consumoCombustivel;
	}*/
	
	@Override
	public void setVeiculo(){
		Scanner entrada = new Scanner(System.in);

		System.out.println("Insira o modelo do carro: ");
		this.modelo = entrada.nextLine();

		System.out.println("Insira a placa do carro: ");
		this.placa = entrada.nextLine();

		this.nivelCombustivel = 20;

		System.out.println("Insira a eficiencia do carro em KM/L: ");
		this.consumoCombustivel = entrada.nextDouble();
		
		entrada.nextLine();

	}

	public void setNivelCombustivel(double novoNivel){
		this.nivelCombustivel = novoNivel;
	}

	public double getNivelCombustivel(){
		return nivelCombustivel;
	}

	@Override
	public void mover(double distancia){
		double consumoMover = distancia/consumoCombustivel;
	
		if(consumoMover > nivelCombustivel){
			System.out.println("Nao eh possivel concluir o percurso total. Abasteça!");
			this.nivelCombustivel = 0;		
		}
		else {
			this.nivelCombustivel -= consumoMover;
			System.out.println("Percurso concluido.");
		}		
	}

	@Override
	public void abastecer(){
		Scanner entrada = new Scanner(System.in);

		System.out.println("Deseja completar?\n1- Sim\n2- Nao");
		int opcao = entrada.nextInt();
		entrada.nextLine();

		switch(opcao){
			case 1: 
				this.nivelCombustivel = 45; 
				System.out.println("Tanque cheio!"); 
				break;
			case 2: 
				System.out.println("Deseja abastecer quantos litros?");
				double abast = entrada.nextDouble();
				double novoNivel = nivelCombustivel + abast;
				if(novoNivel > 45){
					this.nivelCombustivel = 45;
					System.out.println("Tanque cheio! Sobraram " + (novoNivel - 45) + " litros da quantidade desejada.");
				}
				else {
					this.nivelCombustivel = novoNivel;
					System.out.println("Abastecido.");
				}
			default: 
				System.out.println("Valor invalido"); 
				break;
		}

	}

	@Override 
	public void mostrarDetalhes(){
		System.out.println("\nTipo: Carro\nModelo: " + modelo + "\nPlaca: " + placa + "\nNivel de combustivel: " + nivelCombustivel + "L");
		System.out.println("Consumo de combustivel: " + consumoCombustivel + "KM/L");
	}
}
