package Vetores;
public class ExVetor01 {     public static void main(String[] args) {         int[] vetor = {1,2,3,4,5};         int i = 0;         for(int valor : vetor)         {             i++;             System.out.println("Número: " + valor + " na posição " + i);         }     } }
