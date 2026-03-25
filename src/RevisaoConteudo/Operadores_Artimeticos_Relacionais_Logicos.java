package RevisaoConteudo;
/*
Aritmeticos: + (adição), - (subtração), * (multiplicação), / (divisão) e % (módulo ou resto da divisão).
Relacionais: == (igual a), != (diferente de), > (maior que), < (menor que), >= (maior ou igual a) e <= (menor ou igual a).
Lógicos: && (AND lógico), || (OR lógico) e ! (NOT lógico).
*/

public class Operadores_Artimeticos_Relacionais_Logicos {
    public static void main(String[] args) {
        
        mostrarOperadoresAritmeticos();

        System.out.println("===============================");

        mostrarOperadoresRelacionais();

        System.out.println("===============================");

        mostrarOperadoresLogicos();
    }

    public static void mostrarOperadoresAritmeticos() {

        int a = 10;
        int b = 3;

        System.out.println("Operadores Aritméticos:");
        System.out.println("Soma: " + (a + b)); // 13
        System.out.println("Subtração: " + (a - b)); // 7
        System.out.println("Multiplicação: " + (a * b)); // 30
        System.out.println("Divisão: " + (a / b)); // 3 (
        System.out.println("Resto: " + (a % b)); // 1

    }

    public static void mostrarOperadoresRelacionais() {

        int x = 10;
        int y = 20;

        System.out.println("Operadores Relacionais:");
        System.out.println("X é igual a Y? " + (x == y)); // false
        System.out.println("X é diferente de Y? " + (x != y)); // true
        System.out.println("X é maior que Y? " + (x > y));
        System.out.println("X é menor que Y? " + (x < y));
        System.out.println("X é maior ou igual a 10 ?" + (x >= y));
        System.out.println("X é menor ou igual a 10 ?" + (x <= y));

    }

    public static void mostrarOperadoresLogicos(){

        int idade = 18;

        boolean temCarteiraDeMotorista = true;
        boolean podeDirigir = (idade >= 18) && temCarteiraDeMotorista;

        System.out.println("Operadores Lógicos:");
        System.out.println("Pode dirigir? " + podeDirigir); // true
        System.out.println("Não pode dirigir? " + !podeDirigir); // false

    }
}
