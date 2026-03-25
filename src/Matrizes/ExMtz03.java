public class ExMtz03 {
    public static void main(String[] args) {
        int[][] matriz = {
            {2,5},
            {3,6}
        };

        int soma = 0;

        // CORREÇÃO: j++ no segundo loop e dados[i].length para segurança
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                soma += matriz[i][j];
            }
        }

        double media = soma/4.0;

        System.out.print(media);
    }
}
