package Funcoes;
import java.util.Scanner;

public class FuncaoEx5 {
    public static double Maior(double num1, double num2)
    {
       return Math.max(num1, num2);
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Digite dois números:");
            double n1 = sc.nextDouble(), n2 = sc.nextDouble();
            System.out.println("O Número " + Maior(n1,n2) + " é maior");
        }
    }
}
