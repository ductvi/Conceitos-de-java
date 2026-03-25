package Set;
import java.util.HashMap;
import java.util.Map;

public class SetComMap {
    public static void main(String[] args) {

        //Set que exige um índice e um valor.
        Map<Integer, String> produtos = new HashMap<>();

        //Inserindo os produtos no conjunto com chave-valor.
        produtos.put(1, "Teclado");
        produtos.put(2, "Mouse");
        produtos.put(3, "Monitor");
        produtos.put(4, "Impressora");

        System.out.println("Produtos: " + produtos);

        //Busca do produto por ID.
        String produto = produtos.get(2);

        System.out.println("Produto com ID 2: " + produto);

        if(produtos.containsKey(3))
        {
            System.out.println("O Id 3 existe no map.");
        }

        //Verificar se algo existe no map pelo valor
        if(produtos.containsValue("Monitor"));
        {
            System.out.println("O produto 'Monitor' está cadastrado! ");
        }

        //Atualizando a chave 4 do map
        produtos.put(4, "Impressora a Laser");
        System.out.println("Após a atualização: " + produto);

        //Removendo algo do conjunto por sua key.
        produtos.remove(1);
        System.out.println("Após remoção do elemento 1: " + produtos);
    
        // Iterando sobre cada entrada (par chave-valor) do mapa e exibindo o ID e o produto
        for(Map.Entry<Integer, String> entry : produtos.entrySet())
        {
            System.out.println("ID" + entry.getKey() + " -> Produto " + entry.getValue());
        }
    
        //Outra forma de impressão de um Map
        System.out.println("Chaves: " + produtos.keySet() + " Produtos: " + produtos.values());
    
        //Limpando o map
        produtos.clear();
    
        System.out.println("Após a limpeza do map produtos: " + produtos);
    }
}
