package DoWhilePastas;
import java.util.Scanner;
public class ExDo4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;

        do { 
            System.out.println("Digite um número inteiro:");
            num = sc.nextInt();    
        } while (num >= -1);
        System.out.println("Programa Encerrado.");
        sc.close();
    }
}
