/* "Polimorfismo é quando você cria vários 
métodos com o mesmo nome mas com parâmetros 
diferentes em uma classe." */

/*
Na classe Main, chamamos os métodos criados em
Calculadora.java sem a necessidade cria-los de novo.
*/

public class Polimorfismo_Main {
    public static void main(String[] args)
    {
        //Objeto da classe Calculadora.
        Polimorfismo_calculadora c = new Polimorfismo_calculadora();

        System.out.println("Soma de 5 + 3 = " + c.somar(5,3));

        System.out.println("A soma de 5 + 3 + 2 = " + c.somar(5,3,2));
    
        System.out.println("A soma de 1 + 2 + 3 + 4 + 5 = " + c.somar(1,2,3,4,5));
    
        System.out.println("A Soma de 2.5 e 3.5 = " + c.somar(2.5 + 3.5));

        System.out.println("A Soma de 1.1 + 2.2 + 3.3 + 4.4 = " + c.somar(1.1 + 2.2 + 3,3 + 4.4));

    }
}
