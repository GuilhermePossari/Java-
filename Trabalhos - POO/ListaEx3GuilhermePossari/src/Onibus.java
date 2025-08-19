import java.util.Scanner;

public class Onibus implements Veiculo, Manutencao{
	protected String modelo;
	protected String placa;
	protected double nivelCombustivel;
	protected double consumoCombustivel;
	protected int nroPassageiros;
	protected double kmPosManutencao;

	/*public Onibus(String modelo, String placa, double nivelCombustivel, double consumoCombustivel, int nroPassageiros, double kmPosManutencao){
		this.modelo = modelo;
		this.placa = placa;
		this.nivelCombustivel = nivelCombustivel;
		this.consumoCombustivel = consumoCombustivel;
		this.nroPassageiros = nroPassageiros;
		this.kmPosManutencao = kmPosManutencao;

	}*/

	@Override
	public void setVeiculo(){
		Scanner entrada = new Scanner(System.in);

		System.out.println("Insira o modelo do onibus: ");
		this.modelo = entrada.nextLine();

		System.out.println("Insira a placa do onibus: ");
		this.placa = entrada.nextLine();

		this.nivelCombustivel = 150;

		System.out.println("Insira a eficiencia do Onibus em KM/L: ");
		this.consumoCombustivel = entrada.nextDouble();

		System.out.println("Insira a quantidade de passageiros: ");
		this.nroPassageiros = entrada.nextInt();

		this.kmPosManutencao = 0;
		
		entrada.nextLine();

	}

	@Override
	public void mover(double distancia){
		double consumoMover = (distancia / consumoCombustivel) * (1 + (nroPassageiros / 100.0)); 
		kmPosManutencao += distancia;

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
				this.nivelCombustivel = 300; 
				System.out.println("Tanque cheio!"); 
				break;
			case 2: 
				System.out.println("Deseja abastecer quantos litros?");
				double abast = entrada.nextDouble();
				double novoNivel = nivelCombustivel + abast;
				if(novoNivel > 300){
					this.nivelCombustivel = 300;
					System.out.println("Tanque cheio! Sobraram " + (novoNivel - 300) + " litros da quantidade desejada.");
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
	public void realizarManutencao(){
		kmPosManutencao = 0;
	}

	@Override 
	public void mostrarDetalhes(){
		System.out.println("\nTipo: Onibus\nModelo: " + modelo + "\nPlaca: " + placa + "\nNivel de combustivel: " + nivelCombustivel + "L");
		System.out.println("Consumo de combustivel: " + consumoCombustivel + "KM/L\nNumero de passageiros: " + nroPassageiros);
		System.out.println("Quilometragem desde a ultima manutencao: " + kmPosManutencao + "KM");
	}
}
