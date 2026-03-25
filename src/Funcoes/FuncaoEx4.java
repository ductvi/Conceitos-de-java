package Funcoes;
import java.util.Scanner;
public class FuncaoEx4 {
    public static boolean idade(int idade)
    {
            return idade >= 18;
    }
    public static void main(String[] args)
    {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Digite sua idade: ");
            int age = sc.nextInt();
            
            System.out.println(idade(age));
        }
    }
}
