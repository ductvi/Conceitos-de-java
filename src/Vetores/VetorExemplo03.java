package Vetores;
import java.util.Scanner;
public class VetorExemplo03
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[10];

        int pares = 0;

        for(int i = 0; i < 10; i++)
        {
            System.out.println("Digite o número: " + (i + 1) + ": ");
            
            num[i] = sc.nextInt();

            if(num[i] % 2 == 0)
            {
                pares++;
            }
        }

        System.out.println("Qtd de números pares: " + pares);

        sc.close();
    }
}