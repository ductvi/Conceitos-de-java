public class ExMtz04 {
    public static void main(String[] args) {
        int[][] matriz = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        int c = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++){
                if(matriz[i][j] % 2 == 0){
                    c++;
                }
                
            }
        }
        System.out.println(c);
    }
}
