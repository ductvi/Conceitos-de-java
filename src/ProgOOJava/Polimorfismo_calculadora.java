public class Polimorfismo_calculadora {

    /*
    Aqui podemos ver um claro exemplo de polimorfismo
    onde dois métodos possuem o mesmo nome, mas parametros
    diferentes
     */

    /*
    O 1° Método recebe apenas números do tipo inteiro
    As reticencias significam que não há limite para
    quantidade de parametros
    */
    public int somar(int... numeros)
    {
        int soma = 0;
        for (int i : numeros) {
            soma+= i;
        }
        return soma;
    }
    
    /*
    O 2° Método tem o mesmo nome do primeiro, mas
    recebe parametros do tipo Double.
    */
    public double somar(double... numeros)
    {
        int soma = 0;
        for (double i : numeros) {
            soma+= i; //soma = soma + n
        }
        return soma;
    }
}
