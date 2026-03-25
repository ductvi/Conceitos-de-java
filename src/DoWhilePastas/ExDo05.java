package DoWhilePastas;
import java.util.Scanner;
public class ExDo05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        float i = -1.0f;

        do { 
        
            System.out.println("Digitar um número inteiro (0 para terminar)");
            i = sc.nextFloat();

            if(i > 0){
                int c = 0;
                while(i > 0){
                    c++;
                    System.out.println("Contador de números positivos: " + c);
                }
                System.out.println("Contador de números positivos: " + c);
            }
        } while (i != 0);  

        sc.close();
    }
}
