package Funcoes;

public class FuncaoExemplo2 {

    public static void linhasep()
    {
        System.out.println("========================");
    }

    public static void repmsg(String msg, int vzs)
    {
        for (int i = 0; i < vzs; i++) {
            System.out.println(msg);
        }
    }

    public static int valorAbsoluto(int numero)
    {
        if(numero > 0) {
            return -numero;
        }
        return numero;
    }

    public static boolean multiplo(int a, int b)
    {
        return a % b == 0;
    }

    public static char primeiraletra(String nome)
    {
        //Pegar a primeira letra do nome.
        return nome.charAt(0);
    }

    public static void main(String[] args) {
        linhasep();

        repmsg("Estudando funções", 10);

        linhasep();

        int n = -15;

        System.out.println("Valor absoluto de: " + n + " é " + valorAbsoluto(n));
    
        int x = 20, y = 5;

        System.out.println(x + " É multiplo de " + y + "? " + multiplo(x,y));
    
        linhasep();

        String nome = "carlos";

        System.out.println("A primeira letra do nome \"" + nome + "\" é: " + primeiraletra(nome));
    
    }


}