import java.util.Scanner;

public class Atividade4 {
    
    public static void main(String[] args){

        Scanner entrada = new Scanner (System.in);

        double vetor[] = new double[10];

        int media= 0;
        int soma = 0;
        int abaixoMedia = 0;
        int acimaMedia = 0;

        System.out.println("Insira a nota de 10 alunos: ");

        for(int i=0; i < vetor.length  ; i++){

            System.out.println("Digite a nota do " + (i + 1) + "º aluno: ");
            vetor[i] = entrada.nextDouble();

            soma += vetor[i];

        }

        media = soma/10;

        for (int i = 0; i < vetor.length; i++){

            if (vetor[i] < media){
                abaixoMedia++;
            }
            else if (vetor[i] > media){
                acimaMedia++;
            }
        }
        System.out.println("A média da turma é: " + media);
        System.out.println("Abaixo da média: " + abaixoMedia + " alunos");
        System.out.println("Acima da média: " + acimaMedia + " alunos");

        entrada.close();
    }
    
}