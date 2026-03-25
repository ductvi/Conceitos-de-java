package DoWhilePastas;
import java.util.Scanner;
public class ExDo07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite um número para ver sua tabuada.");
        float num = sc.nextFloat();
        System.out.println("Digite até qual número que a tabuada acabe.");
        float t = sc.nextFloat();
        int i = 0;
        t += 1;
        do { 
            System.out.println(num + "X" + i + "=" + num*i);
            i++;
        } while (i != t);
        
        sc.close();
    }
}
