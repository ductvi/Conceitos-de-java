package DoWhilePastas;
import java.util.Scanner;
public class ExDo06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int senha = 1234;
        int tentativa;

        do { 
            System.out.println("Digite a senha:");
            tentativa = sc.nextInt();
            if (tentativa == senha){
                System.out.println("Acesso permitido");
            } else {
                System.out.println("Acesso Negado, tente novamente.");
            }
        } while (senha != tentativa);

        System.out.println("Programa Encerrado.");

        sc.close();
    }
}
