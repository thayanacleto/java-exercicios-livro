class Calculadora {

    // Soma de 2 inteiros
    int soma(int a, int b) {
        return a + b;
    }

    // Soma de 3 inteiros
    int soma(int a, int b, int c) {
        return a + b + c;
    }

    // Soma de dois números decimais
    double soma(double a, double b) {
        return a + b;
    }
}

// Teste
public class TesteSoma {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println(calc.soma(2, 3));         // Saída: 5
        System.out.println(calc.soma(1, 2, 3));      // Saída: 6
        System.out.println(calc.soma(2.5, 3.2));     // Saída: 5.7
    }
}
