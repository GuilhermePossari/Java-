public class Carro {
    private String marca, nome;

    public Carro(String nome, String marca){
        this.nome = nome;
        this.marca = marca;
    }
    public void escolherMarcha(Double velocidade){
        if(velocidade <= 20){
            System.out.println("Primeira marcha.");
        }
        else if(velocidade > 20 && velocidade <= 30){
            System.out.println("Segunda marcha.");
        }
        else if(velocidade > 30 && velocidade <= 55){
            System.out.println("Terceira marcha.");
        }
        else if(velocidade > 55 && velocidade <= 80){
            System.out.println("Quarta marcha.");
        }
        else if(velocidade > 80 && velocidade <= 115){
            System.out.println("Quinta marcha.");
        }
        else if(velocidade > 115){
            System.out.println("Sexta marcha");
        }
    }
}
