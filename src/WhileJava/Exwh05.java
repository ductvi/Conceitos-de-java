package WhileJava;
import java.util.Scanner;
public class Exwh05 {
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       float num = 0.0f;
       float soma = 0.0f;
       int contador = 0;
       while(num != -1){
        System.out.println("Digite um número ('-1' para sair): ");
        num = sc.nextFloat();

        if(num != -1){
            soma += num;
            contador++;
        }
       } 

        var media = soma / contador;

        System.out.println("A soma dos números digitados é: " + soma);
        System.out.println("A média dos números digitados é: " + media);
        System.out.println("Programa encerrado.");     
        sc.close();  
    }
}
