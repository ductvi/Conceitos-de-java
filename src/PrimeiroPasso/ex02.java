import java.util.Scanner;
public class ex02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número");
        int n1 = sc.nextInt();
        System.out.println("Digite outro número");
        int n2 = sc.nextInt();

        if (n1 < n2) {
            System.out.println("O número " + n1 + " é menor que o número " + n2);
        } else if (n1 > n2) {
            System.out.println("O número " + n1 + " é maior que o número " + n2);
        } else {
            System.out.println("Os números são iguais!");
        }
        sc.close();
    }
}
