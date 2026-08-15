import java.util.Scanner;

public class Atividade3 {
    
    public static void main(String[] args){

        Scanner valores = new Scanner (System.in);

        int vetor[] = new int[10];

        int soma = 0;

        int maior = 0;
        int menor;

        System.out.println("Insira 10 valores inteiros: ");

       for(int i=0; i < vetor.length ; i++){
            System.out.println("Digite o " + (i+1) + "º valor: ");
            vetor[i] = valores.nextInt();

            soma += vetor[i];  

       } 

       menor = Integer.MAX_VALUE;
       
       for(int i=0; i < vetor.length ; i++){
       
       if(vetor[i] > maior){
            maior = vetor[i];
        } if(vetor[i] < menor){
            menor = vetor[i];
        }
    }
        System.out.println("O maior valor é: " +maior);
        System.out.println("O menor valor é: " +menor);
        System.out.println("A soma dos valores é: " +soma);

   valores.close();
}

}