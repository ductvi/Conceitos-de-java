package HerancaMultiplaPacote;

public interface  Mae {
    default void imprimirCasaMae()
    {
        System.out.println("===== DADOS DA CASA DA MÃE =====");
        System.out.println("Código: 2");
        System.out.println("Proprietária: Alice Alves");
        System.out.println("Estado: Santa Catarina");
        System.out.println("Cidade: Florianópolis.");
        System.out.println("Valor R$4,500,000,00");
        System.out.println();
        System.out.println();
    }
}

