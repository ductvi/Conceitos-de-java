package SwitchJava;
import java.util.Scanner;
public class exsw2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número");
        int num1 = sc.nextInt();
        System.out.println("Digite outro número");
        int num2 = sc.nextInt();
        System.out.println("Digite a operação desejada: 1 - Soma, 2 - Subtração, 3 - Multiplicação, 4 - Divisão");
        int operacao = sc.nextInt();

        switch (operacao) {
            case 1:
                System.out.println("A soma é:" + (num1 + num2));
                break;
            case 2:
                System.out.println("A subtração é:" + (num1 - num2));
                break;
            case 3:
                System.out.println("A multiplicação é:" + (num1 * num2));
                break;
            case 4:
                if (num2 != 0) {
                    System.out.println("A divisão é:" + (num1 / num2));
                } else {
                    System.out.println("Erro: Divisão por zero não é permitida!");
                }
                break;
            default:
                System.out.println("Operação inválida! Por favor, escolha uma operação entre 1 e 4.");
                break;                
            }

            sc.close();
    }
}
