package SwitchJava;
// Classidficação de Letras.
import java.util.Scanner;
public class exsw3 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Digite uma letra para saber sua classificação:");
            char letra = sc.next().charAt(0);
            
            switch (letra) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                case 'A':
                case 'E':
                case 'I':
                case 'O':
                case 'U':
                        System.out.println("Vogal");
                        break;
                    default:
                        System.out.println("Consoante");
                        }
        }
    }
}
