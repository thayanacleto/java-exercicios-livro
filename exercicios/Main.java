class Pessoa{ 
        String nome;
        String nacionalidade; 
        int idade; 

       void exibirInformações() {
        System.out.println("Nome: " + nome + ", Nacionalidade: " + nacionalidade + ", Idade: " + idade);
           }
      }

public class Main {
   public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa();
        pessoa1.nome = "Luana";
        pessoa1.nacionalidade = "Brasil";
        pessoa1.idade = 29;

        Pessoa pessoa2 = new Pessoa();
        pessoa2.nome = "Ezequiel";
        pessoa2.nacionalidade = "Chile";
        pessoa2.idade = 36;

        pessoa1.exibirInformações();
        pessoa2.exibirInformações();
}
}