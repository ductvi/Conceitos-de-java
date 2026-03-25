package Vetores;
public class VetorExemplo04 {     public static void main(String[] args) {         int[] vetor = {7,3,5,7,2,7,8,1,7,6};          int c = 0;          for(int valor: vetor)         {             if (valor == 7) {                 c++;             }         }          System.out.println("O Número 7 aparece " + c + " vezes.");     } }
