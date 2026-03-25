
import java.util.Scanner;

public class ex04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número inteiro");
        int numero = sc.nextInt();
        if (numero % 3 == 0 && numero % 5 == 0) {
            System.out.println("O número " + numero + " é múltiplo de 3 e 5!");
        } else {
            System.out.println("O número " + numero + " NÃO é múltiplo de 3 e 5!");
        }
        sc.close();
    }
}
