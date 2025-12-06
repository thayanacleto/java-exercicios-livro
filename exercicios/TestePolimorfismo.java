// Superclasse
class Animal {
    void fazerSom() {
        System.out.println("Animal fazendo som");
    }
}

// Subclasse 1
class Cachorro extends Animal {
    @Override
    void fazerSom() {
        System.out.println("Au Au");
    }
}

// Subclasse 2
class Gato extends Animal {
    @Override
    void fazerSom() {
        System.out.println("Miau");
    }
}

// Teste
public class TestePolimorfismo {
    public static void main(String[] args) {
        Animal a1 = new Cachorro();
        Animal a2 = new Gato();

        a1.fazerSom(); // Saída: Au Au
        a2.fazerSom(); // Saída: Miau
    }
}
