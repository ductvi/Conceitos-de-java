package Funcoes;
import java.util.Scanner;
public class FuncaoEx3 {
    public static Double Media(double num1, double num2)
    {
        double media = (num1 + num2) / 2;
        return media;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite dois numeros: ");
        double n1 = sc.nextDouble(), n2 = sc.nextDouble();
        System.out.println("A média dos dois números é: " + Media(n1, n2));

        sc.close();
    }
}
