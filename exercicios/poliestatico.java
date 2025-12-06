public class poliestatico {
    int somar(int a, int b) {
        return a + b;
    }

    double somar(double a, double b) {
        return a + b;
    }

    int somar(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        poliestatico calc = new poliestatico();

        System.out.println(calc.somar(2, 3));         // Chama o primeiro
        System.out.println(calc.somar(2.5, 3.1));     // Chama o segundo
        System.out.println(calc.somar(1, 2, 3));      // Chama o terceiro
    }
}
