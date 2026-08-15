import java.util.Scanner;

public class Atividade2 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        
        double nota [] = new double[4];
        int media = 0;
        int soma = 0;

        for (int i = 0; i < 4; i++){
            System.out.printf("Digite a " + (i +1) + "ª nota: ");
            nota[i] = entrada.nextDouble();
            soma += nota[i]; 
            
        }

        media = soma/4;

            if (media< 6 ){
                
               System.out.println("Aluno reprovado com  média:" +media);

            }else{
                System.out.println("Aluno aprovado com média:" +media);
            } 
         entrada.close();
    }   
           
}

