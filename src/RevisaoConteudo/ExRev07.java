package RevisaoConteudo;
public class ExRev07 {
    public static void main(String[] args) {
        System.out.println("Contar os 10 primeiros múltiplos de 4:");
        for(int i = 4; i < 41; i++)
        {
            if(i % 4 == 0){
            System.out.println("Contador: " + i);
            }
        }
        System.out.println("Programa encerrado.");
    }
}
