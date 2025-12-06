import java.util.Scanner;

public class ExemploMetodo {

    // Método static: pode ser chamado sem criar objeto
    public static void mostrarMensagemEstatica() {
        System.out.println(" Olá! Eu sou um método STATIC. Não precisei de objeto pra ser chamado.");
    }

    // Método comum: precisa de um objeto pra ser chamado
    public void mostrarMensagemNormal() {
        System.out.println(" Olá! Eu sou um método NORMAL. Precisei de um objeto da classe.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite 1 para chamar o método static ou 2 para o método normal:");
        int escolha = scanner.nextInt();

        if (escolha == 1) {
            mostrarMensagemEstatica(); // Chama direto, sem objeto
        } else if (escolha == 2) {
            ExemploMetodo exemplo = new ExemploMetodo(); // Cria o objeto
            exemplo.mostrarMensagemNormal(); // Chama o método normal
        } else {
            System.out.println("Opção inválida! Tente com 1 ou 2.");
        }

        scanner.close();
    }
}
