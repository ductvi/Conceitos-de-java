package Set;
import java.util.HashMap;
import java.util.Map;

public class MapEx1 {
    public static void main(String[] args) {
        Map<String, String> traducao = new HashMap<>();

        traducao.put("Ler", "Read");
        traducao.put("Morango", "Strawberry");
        traducao.put("Cachorro", "Dog");
        traducao.put("Sombra", "Shadow");
        traducao.put("Gato", "Cat");

        System.out.println("Em portugues: " + traducao.keySet() + " In English: " + traducao.values());

        //Verificar se algo existe no map pelo valor
        if(traducao.containsValue("Shadow"));
        {
            System.out.println("A palavra 'Shadow' está cadastrada!");
        }

        traducao.remove("Morango");

        System.out.println("Apos a remoção do ID 'Morango': " + traducao);


    }
}
