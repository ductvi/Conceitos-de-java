public class ExMtz08 {
    public static void main(String[] args) {
        int[][] matriz =
        {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        boolean encontrado = false;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                if(matriz[i][j] == 7)
                {
                    System.out.println("Número 7 detectado na linha: " + i + ", Coluna: " + j);
                    encontrado = true;
                }
            }
        }

        if(!encontrado)
        {
            System.out.println("Número não encontrado.");
        }
    }
}
