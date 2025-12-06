import java.util.Scanner;

public class TanqueDeCombustivel {
    public static void main(String[] args) {
        // Inicializa o scanner para capturar entradas
        Scanner scanner = new Scanner(System.in);

        // Solicita o raio da base e a altura do tanque
        System.out.print("Digite o raio da base do tanque (em metros): ");
        double raio = scanner.nextDouble();
        
        System.out.print("Digite a altura do tanque (em metros): ");
        double altura = scanner.nextDouble();

        // Calcula a área a ser pintada (área lateral + área das duas bases)
        double area = 2 * Math.PI * Math.pow(raio, 2) + 2 * Math.PI * raio * altura;

        // Calcula a quantidade de latas necessárias
        double latas = area / 3;

        // Calcula o custo total
        double custo = latas * 50;

        // Exibe o resultado
        System.out.println("\nA área a ser pintada é: " + area + " metros quadrados.");
        System.out.println("Quantidade de latas necessárias: " + Math.ceil(latas)); // Arredondando para cima
        System.out.println("Custo total: R$ " + custo);

        // Fecha o scanner
        scanner.close();
    }
}

