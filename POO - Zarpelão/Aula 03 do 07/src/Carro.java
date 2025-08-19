public class Carro {
    public String marca, modelo;
    public int velocidade;

    public void escolherMarcha(){
        if(velocidade <= 15){
            System.out.println("Primeira marcha.\n");
        }
        else if(velocidade>15 && velocidade<=30){
            System.out.println("Segunda marcha.\n");
        }
        else if(velocidade>30 && velocidade<=60){
            System.out.println("Terceira marcha.\n");
        }
        else if(velocidade>60 && velocidade<=90){
            System.out.println("Quarta marcha.\n");
        }
        else if(velocidade>90 && velocidade<=120){
            System.out.println("Quinta marcha.\n");
        }
        else if(velocidade>120){
            System.out.println("Sexta marcha.\n");
        }
    }
}
