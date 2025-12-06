public class RecursaoExemplo {

    // Método recursivo que soma números de 1 até n
    public static int somaAteN(int n) {
        if (n == 0) {
            return 0;  // Caso base: parar a recursão
        } else {
            return n + somaAteN(n - 1);  // Chama o método de novo com n-1
        }
    }

    public static void main(String[] args) {
        int resultado = somaAteN(5);
        System.out.println("Soma de 1 até 5: " + resultado);  // Vai imprimir 15
    }
}

