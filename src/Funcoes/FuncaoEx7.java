package Funcoes;
import java.util.Scanner;
public class FuncaoEx7{
    public static String inverter(String txt)
    {
       String invertida = new StringBuilder(txt).reverse().toString();
       return invertida;  
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite uma frase/palavra: ");
        String texto = sc.nextLine();
        System.out.println(inverter(texto));
        sc.close();
    }
}
