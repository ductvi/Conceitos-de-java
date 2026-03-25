package Listas;
import java.util.ArrayList; import java.util.Arrays; import java.util.Collections;  public class ListaEx4 {     public static void main(String[] args) {         ArrayList<Integer> lista = new ArrayList<>(Arrays.asList(10,25,7,40,13));                  int maior = Collections.max(lista);          System.out.println("O Maior número da lista é: " + maior);     } }
