 package Funcoes;

public class FuncaoExemplo1 {

    /* Uma função é um bloco de coódigo que executa uma instrução específica
    que pode ser acionada no método principal(main). Ela pode ter parametros
    que podem ser especificados também no método principal */
    
    public static void mensagem()
        {
            System.out.println("Bem Vindo ao mundo das funções em java!");
        }
    
    public static void saudar(String nome){
        System.out.println("Olá " + nome + "! É um prazer te ter aqui.");
    }

    public static int somar(int a, int b){
        return a + b;
    }

    public static boolean epar(int numero)
    {
        return numero % 2 == 0;
    }

    public static int qua(int num)
    {
        return num * num;
    }
    public static void main(String[] args) {
        mensagem();

        System.out.println("\n  ---------------------------------------- \n");

        // Chamando a função e definindo o parametro.
        saudar("Eduardo");

        System.out.println("\n  ---------------------------------------- \n");
    
        int res = somar(10,5);

        System.out.println("A soma de 10 + 5 = " + res);

        System.out.println("\n  ---------------------------------------- \n");

        int numteste  = 8;

        boolean par = epar(numteste);

        System.out.println("O Número " + numteste + " é par? " + par);
    
        System.out.println("\n  ---------------------------------------- \n");

        int numqua  = 6;

        int resqua = qua(numqua);

        System.out.println("O Quadrado de " + numqua + " é " + resqua);
    
    }
}
