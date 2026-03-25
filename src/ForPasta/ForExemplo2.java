// Importa classes da biblioteca padrão
import java.util.Arrays;   // Permite criar listas facilmente com Arrays.asList()
import java.util.List;     // Estrutura de lista
import java.util.Scanner;  // Permite ler dados digitados pelo usuário

public class ForExemplo2
{
    public static void main(String[] args) {

        // Cria uma lista de Strings com as letras A, B, C, D, E
        List<String> lista = Arrays.asList("A", "B", "C", "D", "E");

        // For-each: percorre cada elemento da lista
        for (String item : lista){

            // Imprime a palavra "item" (não imprime o valor da variável)
            System.out.println(item);

            // Verifica se o item atual é igual a "C"
            if(item.matches("C")) {

                // Se encontrar "C", interrompe o loop
                break;

            }
        }

        // Apenas imprime uma linha em branco
        System.out.println();

        // Cria uma lista de frutas
        List<String> frutas = Arrays.asList("maça", "banana", "laranja");

        // Percorre cada fruta da lista
        for(String fruta : frutas){

            // Imprime o nome da fruta
            System.out.println(fruta);
        }

        // Imprime uma linha vazia
        System.out.println("");

        // Cria um Scanner para ler dados digitados no teclado
        Scanner sc = new Scanner(System.in);

        // Pede para o usuário digitar um número
        System.out.println("Digite um número: ");

        // Lê o número digitado
        int numDigitado = sc.nextInt();

        // Loop que começa em 1 e vai até um número menor que o digitado
        for(int i = 1; i < numDigitado; i++)
        {
            // Imprime os números de 1 até numDigitado - 1
            System.out.println(i);
        }

        // Linha vazia
        System.out.println("");

        // Cria uma lista de números de 1 até 10
        List<Integer> numeros = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        // Percorre cada número da lista
        for(int numero : numeros){

                // Verifica se o número é par (resto da divisão por 2 = 0)
                if(numero % 2 == 0){

                    // Se for par
                    System.out.println(numero + "É par.");

                } else {

                    // Se não for par, é ímpar
                    System.out.println(numero + "É Impar.");
                }
        }

        // Fecha o Scanner (boa prática para liberar recurso)
        sc.close();
    }
}