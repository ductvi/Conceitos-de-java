package Set;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
public class SetEx1 {
    public static void main(String[] args) {

        //Criação do Set para armazernar as palavras
        Set<String> palavras = new HashSet<>();

        Scanner sc = new Scanner(System.in);

        String palavra = "";

        //Enquanto a palavra digitada for diferente de fim, faça
        while(!palavra.equals("fim"))
        {
            System.out.println("Digite uma palavra");
            palavra = sc.nextLine().toLowerCase();

            // Se a palavra for fim, quebre o laço
            if(palavra.equals("fim")){
                break;
            }

            // separa as palavras pelo espaço
            String[] lista = palavra.split(" ");

            // adiciona cada palavra separadamente
            for (String p : lista) {
                palavras.add(p);
            }
        }
        
        //Saída de dados
        System.out.println("Lista de palavras digitadas: " + palavras);
        System.out.println("Quantidade de palavras digitadas: " + palavras.size());
        

        //Criação de um treeSet que armazena as palavras em ordem alfabética
        TreeSet<String> palavrasOrdenadas = new TreeSet<>();

        //Adicionando a lista embaralhada ao TreeSet.
        palavrasOrdenadas.addAll(palavras);

        //saida de dados
        System.out.println("Conjunto em ordem alfabética: " + palavrasOrdenadas);

        System.out.println("Digite uma palavra para verificar se existe no conjunto: ");
        String verificar = sc.nextLine().toLowerCase();

        //Se a lista contem a palavra digitada...
        if(palavras.contains(verificar))
        {
            System.out.println("Elemento detectado! " + verificar);
        } else {
            System.out.println("Elemento não encontrado na lista.");
        }

        sc.close();
    }
}
