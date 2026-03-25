package Set;
import java.util.Scanner;
import java.util.TreeSet;

public class SetEx2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TreeSet<Integer> loteria = new TreeSet<>();

        loteria.add(2);
        loteria.add(10);
        loteria.add(29);
        loteria.add(40);
        loteria.add(12);
        loteria.add(59);

        TreeSet<Integer> tentativa = new TreeSet<>();

        for (int i = 1; i <= loteria.size(); i++) {
            int n;

            //Loop para digitar um número válido
            while (true) {
                System.out.println("==== LOTERIA ===");
                System.out.println("Digite o número " + i + " (1-60): ");
                n = sc.nextInt();

                if (n >= 1 && n <= 60) {
                    break; // número válido → sai do loop
                } else {
                    System.out.println("Número inválido! Digite novamente.");
                }
            }

        tentativa.add(n);
        }

        System.out.println("Números Digitados: " + tentativa);
        System.out.println("Números da Loteria: " + loteria);
        if(tentativa.equals(loteria))
        {
            System.out.println("PARABÉNS, VOCE GANHOU NA LOTO!!!");
        } else {
            System.out.println("Oh, que pena! não foi dessa vez.");
        }

        sc.close();
    }
}