import java.util.Scanner;

public class Atividade6 {
    public static void main(String[] args){

        Scanner numero = new Scanner(System.in);
        int matriz [][] = new int [3][3];

        int soma = 0;


        for(int i=0; i < matriz.length; i++){
            for(int c= 0; c < matriz[i].length; c++){
                System.out.println("Digite um número:");
                matriz[i][c] = numero.nextInt();
            }
        }
        for(int i=0; i < matriz.length; i++){
            for(int c= 0; c < matriz[i].length; c++){
                System.out.print(matriz[i][c] + " ");

            }
            System.out.println();
        }
        for(int i=0; i < matriz.length; i++){
            for(int c= 0; c < matriz[i].length; c++){
                soma += matriz[i][c];
                   
            }
             
        }
            System.out.println("Soma da matriz= " + soma);

        System.out.println("Diagobal principal ");
        for (int i = 0; i < matriz.length; i++) {
             
                System.out.print(matriz[i][i] + " ");
            }
            
             numero.close();
        }

    }
