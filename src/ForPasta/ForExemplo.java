public class ForExemplo {
    public static void main(String[] args){
        System.out.println("Contar de 1 até 10");

        // Criação da VARIÁVEL i, ENQUANTO i for menor que 10, INCREMENTE
        for(int i = 0; i <=  10; i++){

            System.out.println("Valor de I:" + i);

        }

        System.out.println("EX 2 - Contar de 10 até 1.");

        for(int i = 10; i >= 0; i--){
            System.out.println("Contador de I: "+ i);
        }

        System.out.println("EX 3 - Mostrar apenas números de 2 a 20.");

        //ENQUANTO i não for 20, o contador irá incrementar de 2 em 2.
        for(int i = 0; i <= 20; i += 2){
            System.out.println("Contador de 2 em 2: " + i);
        }

        System.out.println("EX 4 - Somar todos os números de 1 a 100");

        int soma = 0;

        for(int i = 1; i <= 100; i++){
            soma += i;
        }

        System.out.println("A Soma é:" + soma);
    }
}
