package WhileJava;
import java.util.Scanner; public class Exwh03 {     public static void main(String[] args) {         Scanner sc = new Scanner(System.in);         int num = -1;         while(num != 0){         System.out.print("Digite um número (0 para sair): ");         num = sc.nextInt();         }         System.out.println("Programa encerrado.");         sc.close();     } }
