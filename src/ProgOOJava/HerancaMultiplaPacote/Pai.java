package HerancaMultiplaPacote;

public interface  Pai {
    default void imprimircasapai(){
        System.out.println("===== DADOS CASA PAI =====");
        System.out.println("Código: 1");
        System.out.println("Proprietário: Mateus Alves");
        System.out.println("Estado: Santa Catarina");
        System.out.println("Cidade: Lages");
        System.out.println("Valor: 500,000,00");
        System.out.println();
        System.out.println();
    }
}

