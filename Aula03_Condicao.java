public class Aula03_Condicao{
    public static void main(String[] args){
        double nota = 5.5;

        if(nota>=7.0){
            System.out.println("Aprovado direto");

        }else if(nota>=5.0){
            System.out.println("Recuperação Ainda há chance.");

        }else {System.out.println("Reprovado");}
    }
}
