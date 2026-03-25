package Set;

// Importando as classes necessárias
import java.util.HashSet;
import java.util.Set;

public class SetExemplo1 {
    public static void main(String[] args) {

        // Criação de um Set (não permite duplicatas e não mantém ordem)
        Set<String> frutas = new HashSet<>();
        
        // Adicionando elementos (duplicados são ignorados automaticamente)
        frutas.add("Maça");
        frutas.add("Banana");
        frutas.add("Laranja");
        frutas.add("Abacate");
        frutas.add("Manga");
        frutas.add("Maça"); // duplicado → será ignorado

        // Exibindo o conjunto (ordem pode ser diferente da inserção)
        System.out.println("Frutas: " + frutas);

        // Verificando se um elemento existe no Set
        if(frutas.contains("Banana")) {
            System.out.println("Banana está presente.");
        } else {
            System.out.println("Banana não está presente.");
        }

        // Removendo um elemento
        frutas.remove("Laranja");
        System.out.println("Após remover Laranja: " + frutas);

        // "Editando" um elemento (precisa remover e adicionar outro)
        if(frutas.contains("Manga")) {
            frutas.remove("Manga");
            frutas.add("Melancia");
        }

        System.out.println("Após editar manga para melancia: " + frutas);

        // Criando um novo Set para armazenar frutas filtradas
        Set<String> filtradas = new HashSet<>();

        // Filtrando frutas que começam com a letra "M"
        for (String fruta : frutas) {
            if(fruta.startsWith("M")) {
                filtradas.add(fruta);
            }
        }

        System.out.println("Frutas que começam com a letra M: " + filtradas);

        // Criando outro conjunto de frutas
        Set<String> frutas2 = new HashSet<>();

        frutas2.add("Pera");
        frutas2.add("Uva");
        frutas2.add("Abacaxi");

        // Juntando os conjuntos (união)
        frutas2.addAll(frutas);

        System.out.println("Após juntar os conjuntos: " + frutas2);

        // Interseção (elementos em comum entre frutas e frutas2)
        Set<String> interseccao = new HashSet<>(frutas);
        interseccao.retainAll(frutas2);

        System.out.println("Intersecção: " + interseccao);

        // Diferença (elementos que estão em frutas mas não em frutas2)
        Set<String> diferenca  = new HashSet<>(frutas);
        diferenca.removeAll(frutas2);

        System.out.println("Diferença: " + diferenca);

        // Limpando completamente o conjunto
        frutas.clear();
        System.out.println("Após limpar: " + frutas);
    }
}