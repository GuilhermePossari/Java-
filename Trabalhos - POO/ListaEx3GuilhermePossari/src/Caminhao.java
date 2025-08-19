import java.util.Scanner;

public class Caminhao implements Veiculo{
	protected String modelo;
	protected String placa;
	protected double nivelCombustivel;
	protected double consumoCombustivel;
	protected double carga;

	/*public Caminhao(String modelo, String placa, double nivelCombustivel, double consumoCombustivel, double carga){
		this.modelo = modelo;
		this.placa = placa;
		this.nivelCombustivel = nivelCombustivel;
		this.consumoCombustivel = consumoCombustivel;
		this.carga = carga;

	}*/

	@Override
	public void setVeiculo(){
		Scanner entrada = new Scanner(System.in);

		System.out.println("Insira o modelo do caminhao: ");
		this.modelo = entrada.nextLine();

		System.out.println("Insira a placa do caminhao: ");
		this.placa = entrada.nextLine();

		this.nivelCombustivel = 250;

		System.out.println("Insira a eficiencia do caminhao em KM/L: ");
		this.consumoCombustivel = entrada.nextDouble();

		System.out.println("Insira a carga do caminhao em KG: ");
		this.carga = entrada.nextDouble();

		entrada.nextLine();

	}

	@Override
	public void mover(double distancia){
		double consumoMover = (distancia / consumoCombustivel) * (1 + (carga / 100.0)); 
	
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
				this.nivelCombustivel = 500; 
				System.out.println("Tanque cheio!"); 
				break;
			case 2: 
				System.out.println("Deseja abastecer quantos litros?");
				double abast = entrada.nextDouble();
				double novoNivel = nivelCombustivel + abast;
				if(novoNivel > 500){
					this.nivelCombustivel = 500;
					System.out.println("Tanque cheio! Sobraram " + (novoNivel - 500) + " litros da quantidade desejada.");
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
		System.out.println("\nTipo: Caminhao\nModelo: " + modelo + "\nPlaca: " + placa + "\nNivel de combustivel: " + nivelCombustivel + "L");
		System.out.println("Consumo de combustivel: " + consumoCombustivel + "KM/L\nCarga: " + carga + "KG");
	}
}
