import java.util.Scanner;

public class Atividade5 {
    
    public static void main(String[] args){
        
        Scanner numero = new Scanner(System.in);

        double vetor [] = {10, 25, 8, 32, 17, 40, 5, 12};

        System.out.println("Informe um número:");
        vetor[0] = numero.nextDouble();

        for (int i = 0; i < vetor.length; i++){

            if (vetor[i] != vetor[0]){
                System.out.println("Número do vetor encontrado na posição" + i);
            }

        }
        numero.close();
    }
}
