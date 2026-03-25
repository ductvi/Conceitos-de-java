import java.util.Scanner;
public class ex08 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número:");
        float n1 = sc.nextFloat();
        System.out.println("Digite um outro número:");
        float n2 = sc.nextFloat();

        var calculo = (n1 + n2/2);
        
        if (calculo >= 7.0) {
            System.out.println("Aprovado, Média: " + calculo); 
        } else if (calculo >= 5.0 && calculo < 7.0) {
            System.out.println("Recuperação, Média: " + calculo);
        } else {
            System.out.println("Reprovado, Média: " + calculo);
        }

        sc.close();
    }
}
