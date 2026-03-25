package Funcoes;
import java.util.Scanner;
public class FuncaoEx9 {
    public static void contador(int num)
    {
        for (int i = 0; i <= num; i++) {
            System.out.println(i + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Digite um número para contarmos ate ele:");
            int n = sc.nextInt();
            contador(n);
        }
    }
}
