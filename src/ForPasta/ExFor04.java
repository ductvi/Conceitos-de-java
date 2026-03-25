import java.util.Scanner;

public class ExFor04 {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            double soma = 0;
            
            for(int i = 1; i <= 10; i++){
                System.out.println("Digite um número");
                double n = sc.nextDouble();
                soma += n;
            }
            
            double media = soma / 10;
            System.out.println("Média: " + media);
        }
    }
}