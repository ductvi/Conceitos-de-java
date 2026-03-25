public class ExMtz05 {
    public static void main(String[] args) {
        int[][] matriz = {
            {1,2},
            {3,4},
            {5,6}     
        };

        int linhas = matriz.length;
        int colunas = matriz[0].length;

        int[][] transportar = new int[colunas][linhas];

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                transportar[j][i] = matriz[i][j];
            }
        }
        
        for (int i = 0; i < transportar.length; i++) {
            for (int j = 0; j < transportar[i].length; j++) {
                System.out.print(transportar[i][j] + "");
            }
            System.out.println();
        }
    }
}
