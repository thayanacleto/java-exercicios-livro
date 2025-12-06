public class PharseOMatic {
    public static void main(String[] args) {
        String[] listaDePalavras = { "um", "taylor", "cantora", "programação", "java", "cachorro", "gato", "carro", "bicicleta", "computador" };
        
        String[] listaDePalavras2 = { "casa", "pc", "mesa", "cadeira", "carro", "bicicleta", "computador", "celular", "tablet", "notebook" };

        String[] listaDePalavras3 = { "azul", "vermelho", "verde", "amarelo", "preto", "branco", "cinza", "roxo", "laranja", "rosa" }; 

        int oneLength = listaDePalavras.length; 
        int twoLength = listaDePalavras2.length;
        int threeLength = listaDePalavras3.length;


        java.util.Random randomGenerator = new java.util.Random();
        int rand1 = randomGenerator.nextInt(oneLength);
        int rand2 = randomGenerator.nextInt(twoLength);
        int rand3 = randomGenerator.nextInt(threeLength);
        String phrase = listaDePalavras[rand1] + " " + listaDePalavras2[rand2] + " " + listaDePalavras3[rand3];
        System.out.println("A frase gerada é: " + phrase);
    }
}
