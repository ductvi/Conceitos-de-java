package Vetores;
import java.util.Scanner;
public class ExVetor04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("MÉDIA ARITMÉTICA COM 5 NÚMEROS");
        System.out.println("==============================");
        double[] vetor = new double[5];
        double soma = 0;
        for(int i = 0; i < vetor.length; i++)
        {
            System.out.println("Digite um número");
            vetor[i] = sc.nextDouble();
            System.err.println("==============================");
            soma += vetor[i];
        }

        double media = (soma/vetor.length);
        System.out.println("Média dos 5 números: " + media);
        System.out.println("Programa finalizado.");
        sc.close();
    }
}
