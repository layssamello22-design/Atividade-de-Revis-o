import java.util.Scanner;

public class Atividade7 {
    public static void main (String [] args){

        Scanner valores = new Scanner(System.in);

        double[][] notas = new double[5][3];
        int soma = 0;
        int media = 0;

        for (int i = 0; i < notas.length; i++) {
            soma=0;
            for (int j = 0; j < notas[i].length; j++) {
                System.out.println("Insira a " + (j+1) + " º nota do " + (i+1) + " º aluno:");
                notas[i][j] = valores.nextDouble();

                soma += notas[i][j];

            }
            media = soma/3;

            System.out.println("A média do " + (i+1) + "º aluno é = " + media);

            if (media < 6){
                System.out.println("Aluno reprovado!");
            } else{
                System.out.println("Aluno aprovado!");
            }
            
            
        }
    valores.close();
    }
    
}
