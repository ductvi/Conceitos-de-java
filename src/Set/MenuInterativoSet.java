package Set;

import java.util.HashSet;
import java.util.Set;
import java.util.Scanner;

public class MenuInterativoSet {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      
      Set<String> conjunto = new HashSet<>();

      int opcao;

      do{
        System.out.println("\n ===== MENU SET =====");
        System.out.println("1. Adicionar elemento");
        System.out.println("2. Remover elemento");
        System.out.println("3. Editar elemento");
        System.out.println("4. Listar elementos");
        System.out.println("5. Listar conjunto");
        System.out.println("0. Sair");
        opcao = sc.nextInt();

        sc.nextLine();

        switch(opcao)
        {
            case 1: //Adicionar
                System.out.println("Digite o elemento para adicionar");
                String nome = sc.nextLine();
                if(conjunto.add(nome))
                {
                    System.out.println("Elemento adicionado!");
                } else {
                    System.out.println("Elemento já existe no conjunto.");
                }
                break;
            case 2: //Remover
                System.out.println("Digite o elemento a ser removido");
                String rem = sc.nextLine();
                if(conjunto.remove(rem))
                {
                    System.out.println("Elemento removido!");
                } else
                {
                    System.out.println("Não existe este elmento no conjunto.");
                }
                
                break;
            case 3: //Editar
                System.out.println("Informe o elemento a ser alterado");
                String antigo = sc.nextLine();
                if(conjunto.contains(antigo))
                {
                    System.out.println("Digite o elemento que quer colocar no lugar: ");
                    String novov = sc.nextLine();
                    conjunto.remove(antigo);
                    conjunto.add(novov);
                } else 
                {
                    System.out.println("Não existe o elemento escrito no conjunto.");
                }
                break;
            case 4: //Listar
                if(conjunto.isEmpty())
                {
                    System.out.println("O Conjunto está vazio.");
                } else 
                {
                    System.out.println("Elementos no conjunto: " + conjunto);
                }
                break;
            case 5: //Limpar
                conjunto.clear();
                System.out.println("Conjunto limpo!");
                break;
            case 0: //Sair
                System.out.println("Saindo do programa...");
                break;
            default:
                System.out.println("Opção Inválida!");
                break;
        }

      } while(opcao != 0);


      sc.close();
    }
}
