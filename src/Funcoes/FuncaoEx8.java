package Funcoes;
import java.util.Scanner;
public class FuncaoEx8 {
    public static String Vogal(String txt)
    {
        String resultado = "";
        for (int i = 0; i < txt.length(); i++) {
            char letra = txt.charAt(i);
            switch(letra)
            {
                case 'a', 'e', 'i', 'o', 'u' -> resultado += letra;
            }
        }
        return resultado;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite uma palavra ou frase");
        String texto = sc.nextLine().toLowerCase();
        System.out.println(Vogal(texto));
        sc.close();
    }
}
