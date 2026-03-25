package DoWhilePastas;
import java.util.Scanner;
public class ExDo3 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int num;
            
            do{
                System.out.println("Digite um número inteiro");
                num = sc.nextInt();
            } while(num != 0);
            
            System.out.println("Programa Encerrado.");
        }
    }
    
}
