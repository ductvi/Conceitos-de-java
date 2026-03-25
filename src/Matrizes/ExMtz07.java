public class ExMtz07 {
    
    public static void main(String[] args) {
        int[][] m1 = 
        {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        int[][] m2 = 
        {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        int[][] soma = new int [3][3];

        for(int i = 0; i < m1.length; i++)
        {
            for (int j = 0; j < m1.length; j++) {
                soma[i][j] = m1[i][j] + m2[i][j];   
            }
        }

        for (int i = 0; i < soma.length; i++) {
            for (int j = 0; j < soma.length; j++){
                System.out.print(soma[i][j] + " ");
            }
            System.out.println();
        }
        
    }
}
