public class Matriz {
    public static void main(String[] args) {
        // Matriz é uma união de vetores, uma lista de listas.
        int[][] matriz = {
            //C: 0, 1, 2
            {1, 2, 3}, //L: 0
            {4, 5, 6}, //L: 1
            {7, 8, 9}  //L: 2
        };

        System.out.println("Exemplo 1 - Imprimindo uma matriz 3 por 3.");

        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {
                System.out.print(matriz[linha][coluna] + " ");
            }
        }

        System.out.println();
        System.out.println("\n===================================\n");

        // Criação de uma matriz 2x3
        int[][] tabela = new int[2][3];

        tabela[0][0] = 10;
        tabela[0][1] = 20;
        tabela[0][2] = 30;

        tabela[1][0] = 40;
        tabela[1][1] = 50;
        tabela[1][2] = 60;

        System.out.println("Exemplo 2 - Preenchendo matriz manualmente");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(tabela[i][j] + " "); // Usei print para ficar na mesma linha
            }
            System.out.println();
        }

        System.out.println("\n===================================\n");

        int[][] dados = {
            {5, 10},
            {15, 20}
        };
        int soma = 0;

        // CORREÇÃO: j++ no segundo loop e dados[i].length para segurança
        for (int i = 0; i < dados.length; i++) {
            for (int j = 0; j < dados[i].length; j++) {
                soma += dados[i][j];
            }
        }

        System.out.println("Exemplo 3 - Soma de todos os elementos da matriz: " + soma);
        System.out.println("\n===================================\n");

        int[][] numeros = {
            {7, 2, 9},
            {1, 6, 3},
        };

        int maior = numeros[0][0];

        // CORREÇÃO: Usando numeros[i].length para evitar erro de índice em matrizes não quadradas
        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[i].length; j++) {
                if (numeros[i][j] > maior) {
                    maior = numeros[i][j];
                }
            }
        }
        System.out.println("Exemplo 4 - Maior número da matriz: " + maior);

        System.out.println("\n===================================\n");

        int[][] quadrada = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Exemplo 5 - Diagonal Principal da matriz: ");

        for (int i = 0; i < quadrada.length; i++) {
            System.out.println(quadrada[i][i]);
        }
    }
}