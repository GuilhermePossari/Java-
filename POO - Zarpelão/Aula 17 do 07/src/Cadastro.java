import java.util.Scanner; 

public class Cadastro {
      public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);

       System.out.println("Insira o nome do gerente: ");
       String nome = entrada.nextLine();

       System.out.println("Insira o salario do gerente: ");
       double salario = entrada.nextDouble();

       Gerente gerente = new Gerente(nome, salario);

       System.out.println("Aperte 1 para aumentar seu salario em 10% e 2 para aumentar seu salario com uma porcentagem escolhida: ");
       int opcao = entrada.nextInt();

       double newSalario = 0;
       switch (opcao) {
        case 1:
         gerente.raiseSalary();
         newSalario = gerente.getSalario();
         break;
        case 2:
         System.out.println("Insira a taxa de aumento: ");
         double taxa = entrada.nextDouble();
         gerente.raiseSalary(taxa);
         newSalario = gerente.getSalario();
        default:
         System.out.println("Opcao invalida.");
         break;
       }

       System.out.println("Gerente: " + nome + "\nSalario novo: " + newSalario);

       entrada.close();
      }
}
