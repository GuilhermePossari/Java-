public class Gerente {
    private String nome;
    private double salario;

    public Gerente(String a, double b){
        this.nome = a;
        this.salario = b;
    }

    public String getGerente(){
        return nome;
    }

    public double getSalario(){
        return salario;
    }

    public void raiseSalary(){
        this.salario *= 1.10;
    }

    public void raiseSalary(double taxa){
        this.salario *= (1+taxa);
    }
}
