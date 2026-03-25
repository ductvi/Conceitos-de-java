import java.util.Scanner;
public class ExMtz02 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int [][] matriz = new int[2][2];
            
            for(int i = 0; i < 2; i++)
            {
                for(int j = 0; j < 2; j++)
                {
                    System.out.println("Digite um número para linha " + i + " e coluna " + j);
                    matriz[i][j] = sc.nextInt();
                }
            }
            
            System.out.println("Matriz Digitada, Resultado: ");
            
            for(int i = 0; i < 2; i++)
            {
                for(int j = 0; j < 2; j++)
                {
                    System.out.print(matriz[i][j]);
                }
                System.out.println();
            }
        }
    }
}
