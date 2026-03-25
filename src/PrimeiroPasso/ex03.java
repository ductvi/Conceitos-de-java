import java.util.Scanner;

public class ex03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número inteiro");
        int numero = sc.nextInt();

        if (numero >= 10 && numero <= 100)
        {
            System.out.println("O número " + numero + " está entre 10 e 100!");
        } else {
            System.out.println("O número " + numero + " NÃO está entre 10 e 100!");
        }
        sc.close();
    }
}
