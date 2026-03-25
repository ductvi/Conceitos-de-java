package RevisaoConteudo;
public class ExRev01 {
    public static void main(String[] args){
        for(int i = 1; i < 10; i++){
            if(i % 7 == 0){
                System.out.println("O Número " + i + " é múltiplo de 7, encerrando programa...");
                System.out.println("Programa encerrado.");
                break;
            }
            System.out.println("Número:" + i);
        }
    }
}
