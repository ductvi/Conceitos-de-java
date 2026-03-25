package Listas;
// Importa classes necessárias para trabalhar com listas
import java.util.ArrayList; // Lista dinâmica (mais usada no Java)
import java.util.Arrays;    // Facilita criar listas rapidamente
import java.util.List;      // Interface base de listas

public class ListasExemplo6 {
    
    public static void main(String[] args) {

        System.out.println("=== Slicing de Listas em Java (Simulando) ===");

        // Cria uma lista com números de 0 a 9
        ArrayList<Integer> lista = new ArrayList<>(Arrays.asList(
            0,1,2,3,4,5,6,7,8,9
        ));

        // Mostra a lista completa
        System.out.println("Lista original: " + lista);

        // subList(início, fim)
        // IMPORTANTE: o índice final NÃO é incluído
        // Aqui pega do índice 1 até o 3 (o 4 não entra)
        List<Integer> subconjunto = lista.subList(1, 4);

        // Resultado: [1, 2, 3]
        System.out.println("\n Subconjunto [1,4]: " + subconjunto);

        // Pega do início (0) até o índice 1 (2 não entra)
        List<Integer> primeiroselementos = lista.subList(0, 2);

        System.out.println("Primeiros elementos [:2]: " + primeiroselementos);

        // Pega do índice 2 até o final da lista
        List<Integer> elementosdepoisde2 = lista.subList(2, lista.size());

        // Resultado: [2, 3, 4, 5, 6, 7, 8, 9]
        System.out.println("Elementos a partir do índice 2: " + elementosdepoisde2);

        ArrayList<Integer> elementosalternados = new ArrayList<>();

        // Loop que pula de 2 em 2 (i += 2)
        // Isso simula um "step" (como em Python [::2])
        for (int i = 0; i < lista.size(); i+= 2) {
            // Pega elemento do índice atual e adiciona na nova lista
            elementosalternados.add(lista.get(i));
        }

        // Resultado: [0, 2, 4, 6, 8]
        System.out.println("Elementos alternados [: 2]: " + elementosalternados );

        ArrayList<Integer> subconjuntoalternado = new ArrayList<>();

        // Vai do índice 0 até 7 (i < 8), pulando de 2 em 2
        for (int i = 0; i < 8; i+= 2) {
            subconjuntoalternado.add(lista.get(i));
        }

        // Resultado: [0, 2, 4, 6]
        // OBS: o nome "[2:8:2]" não bate com o código (na prática começa do 0)
        System.out.println("Subconjunto alternado [2:8:2]: " + subconjuntoalternado);

        // Acesso direto a posições específicas da lista
        System.out.println("lista[2] = "+ lista.get(2)); // 2
        
        System.out.println("lista[4] = "+ lista.get(4)); // 4
        
        System.out.println("lista[6] = "+ lista.get(6)); // 6
        
    }
}