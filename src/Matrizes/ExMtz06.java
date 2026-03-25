import java.util.Arrays; // Importa a classe para usar o método Arrays.toString()

public class ExMtz06 {
    public static void main(String[] args) {
        // Declaração e inicialização da matriz 3x3
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = matriz.length; // Armazena o tamanho da matriz (neste caso, 3)

        /* * PARTE 1: INVERSÃO DE LINHAS OPOSTAS
         * Este loop percorre as linhas até a metade (n / 2). 
         * Ele troca os elementos da linha 'i' com os da linha 'n - 1 - i'.
         */
        for (int i = 0; i < n / 2; i++) {
            for (int j = 0; j < n; j++) {
                // Guarda o valor atual em uma variável temporária
                int temp = matriz[i][j];
                
                // O elemento de cima recebe o elemento simétrico do fundo
                // Ex: matriz[0][0] troca com matriz[2][2]
                matriz[i][j] = matriz[n - 1 - i][n - 1 - j];
                
                // O elemento do fundo recebe o valor que estava no topo
                matriz[n - 1 - i][n - 1 - j] = temp;
            }
        }

        /* * PARTE 2: TRATAMENTO DA LINHA CENTRAL
         * Se a matriz for de tamanho ímpar (como 3x3), o loop acima não mexe na linha do meio.
         * Precisamos inverter os elementos da linha central entre si.
         */
        if (n % 2 != 0) {
            int meio = n / 2; // Índice da linha central (no 3x3, é o índice 1)
            
            // Percorre apenas até a metade das colunas da linha central
            for (int j = 0; j < n / 2; j++) {
                int temp = matriz[meio][j];
                
                // Troca o elemento da esquerda pelo da direita na mesma linha
                // Ex: o 4 (índice 0) troca com o 6 (índice 2). O 5 (centro) fica parado.
                matriz[meio][j] = matriz[meio][n - 1 - j];
                matriz[meio][n - 1 - j] = temp;
            }
        }

        /* * PARTE 3: EXIBIÇÃO
         * Percorre cada "array" (linha) dentro da matriz e imprime formatado.
         */
        System.out.println("Matriz Invertida (180 graus):");
        for (int[] linha : matriz) {
            // Arrays.toString cria uma string visual: [elemento1, elemento2, ...]
            System.out.println(Arrays.toString(linha));
        }
    }
}