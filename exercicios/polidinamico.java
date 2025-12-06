class Animal {
    void fazerSom() {
        System.out.println("Som genérico");
    }
}

class Cachorro extends Animal {
    void fazerSom() {
        System.out.println("Au Au");
    }
}

class Gato extends Animal {
    void fazerSom() {
        System.out.println("Miau");
    }
}

public class polidinamico {
    public static void main(String[] args) {
        Animal a = new Cachorro(); 
        a.fazerSom();

        Animal nanica = new Gato();
        nanica.fazerSom();
    }
}
