import java.util.Arrays;   // Importa utilitários para manipular arrays (como converter para lista)
import java.util.List;     // Importa a interface List para armazenar coleções de dados
import java.util.Scanner;  // Importa a ferramenta para leitura de entrada do teclado

public class ExFor05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite palavras separadas por vírgula:");
        String palavras = sc.nextLine();

        // .split(",") fatia a String original em pedaços sempre que encontra uma vírgula e guarda em um array
        String[] arrayPalavras = palavras.split(",");

        // Converte o Array (fixo) para uma List (dinâmica), facilitando o uso de métodos de coleção
        List<String> listaPalavras = Arrays.asList(arrayPalavras);

        // Laço "For-Each": para cada String (que chamamos de 'tamanho') dentro de 'listaPalavras'
        for(String tamanho : listaPalavras)
        {
            // .length() verifica a quantidade de caracteres da String atual no laço
            if(tamanho.length() > 4) {
                System.out.println(tamanho);
            }
        }
        
        // Boa prática: fechar o scanner após o uso para liberar recursos de memória
        sc.close(); 
    }
}