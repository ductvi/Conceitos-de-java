package Funcoes;
import java.util.Scanner;
public class FuncaoEx2 {

    public static int fatorial(int n)
    {
        int fat = 1;
        int i = 1;
        while( i <= n){
            fat *= i;
            i++;
        }
        return fat;
    }
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Digite um número para calcular o fatorial");
            int num = scanner.nextInt();
            
            System.out.println(fatorial(num));
        }
    }
}
