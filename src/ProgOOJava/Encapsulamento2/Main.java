package Encapsulamento2;

public class Main {
    public static void main(String[] args) {
        Exemplo e = new Exemplo();

        System.out.println("=== TESTANDO NO MESMO PACOTE ===");
        System.out.println(e.publico);
        System.out.println(e.atributo);
        System.out.println(e.atributoprotegido);
        System.out.println("\n\n");
        // System.out.println(atributoPrivado);
        e.mostrar(); //A Função mostra todos os tipos menos a privada.
        
    }
}

