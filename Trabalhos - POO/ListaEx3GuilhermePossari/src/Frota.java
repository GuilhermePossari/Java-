import java.util.ArrayList;
import java.util.Scanner;

public class Frota{
	protected ArrayList<Veiculo> frota;

	public Frota(){
		frota = new ArrayList<>();
	}

	public void add(Veiculo v){
		frota.add(v);
		System.out.println("Veiculo cadastrado");
	}

	public void moverVeiculo(int indice, double distancia){
		(frota.get(indice)).mover(distancia);
	}

	public void abastecerVeiculo(int indice){
		(frota.get(indice)).abastecer();
	}

	public void manutencaoVeiculo(){
		Scanner entrada = new Scanner(System.in);
		int onibusCount = 0;

		for(Veiculo verifica : frota){
			if(verifica instanceof Manutencao){
				onibusCount++;
			}
		}
		
		if(onibusCount == 0){
			System.out.println("Nao ha nenhum onibus na frota");
			return;
		}

		System.out.println("Deseja realizar manutencao em todos ou em apenas um onibus?");
		System.out.println("[1] Todos\n[2] Escolher onibus");
		int opcao = entrada.nextInt();

		switch(opcao){
			case 1:
				for(Veiculo registro : frota){
					if(registro instanceof Manutencao){
						Manutencao onibus = (Manutencao) registro;
						onibus.realizarManutencao();
					}
				}
				System.out.println("Manutençao geral realizada.");
				break;

			case 2: 
				System.out.println("Em qual onibus deseja realizar manutencao?");
				int indice = entrada.nextInt();
				if(frota.get(indice) instanceof Manutencao){
					Manutencao onibus = (Manutencao)frota.get(indice);
					onibus.realizarManutencao();
					System.out.println("Manutencao individual realizada.");
				}
				else {
					System.out.println("O veiculo escolhido nao e um onibus");
				}
				break;

			default:
			       System.out.println("Opcao invalida");
		       	       break;
		}
	
	}

	public void mostrarFrota(){
		for(Veiculo atual : frota){
			atual.mostrarDetalhes();
		}
	}

	public int tamanho(){
		return frota.size();
	}
}
