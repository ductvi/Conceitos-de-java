package Funcoes;
import java.util.Scanner;
public class FuncaoEx6 {
    public static int  tamanho(String tam)
    {
        return tam.length();
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Digite a palavra pra contar o número de caracteres: ");
            String palavra = sc.nextLine();
            
            System.out.println("O Número de caracteres é: " + tamanho(palavra));
        }
    }
}
