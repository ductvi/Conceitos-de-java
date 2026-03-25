package Listas;
import java.util.ArrayList;
import java.util.Arrays;

public class ListaEx2 {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(5,10,15,20,30));
        int soma = 0;

        for(int num : nums)
        {
            soma += num;
        }

        System.out.println("A soma dos valores da lista é: " + soma);
    }
}
