public class Atividade1 {
    String nome;
    int idade;
    double altura;
    double peso;
    String cnh;

    public static void main(String[] args) {

        Atividade1 pessoa = new Atividade1();
        pessoa.nome = "Layssa";
        pessoa.idade = 24;
        pessoa.altura = 1.66;
        pessoa.peso = 55;
        pessoa.cnh = "Sim";

        System.out.println("Nome: "+ pessoa.nome);
        System.out.println("Idade:" + pessoa.idade);
        System.out.println("Altura:" + pessoa.altura);
        System.out.println("Peso:"+ pessoa.peso);
        System.out.println("Possui CNH? " + pessoa.cnh);
    
        
    }
}
