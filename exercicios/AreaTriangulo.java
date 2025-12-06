import java.util.Scanner; 

public class AreaTriangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // declarando variáveis
        double base, altura, area; 

        //entrada de dados
        System.out.print("Digite a base do triâgulo: ");
        base = scanner.nextDouble();

        System.out.print("Digite a altura do triângulo: ");
        altura = scanner.nextDouble();

        // Processamento
       area = (base * altura) / 2; 

       // saída 
       System.out.println("A área do triangulo é: " + area); 

       scanner.close();





    }
}
