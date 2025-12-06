class Animal {
    void fazerSom() {
        System.out.println("Som genérico de animal");
    }
}

class Cachorro extends Animal {
    @Override
    void fazerSom() {
        System.out.println("Au Au");
    }
}

class Gato extends Animal {
    @Override
    void fazerSom() {
        System.out.println("Miau");
    }
}

public class variavelpolimorfica {
    public static void main(String[] args) {
        // Variável polimórfica:
        Animal meuAnimal;

        meuAnimal = new Cachorro();
        meuAnimal.fazerSom(); // Saída: Au Au

        meuAnimal = new Gato();
        meuAnimal.fazerSom(); // Saída: Miau
    }
}
