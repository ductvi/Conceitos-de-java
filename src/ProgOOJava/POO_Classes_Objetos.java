
package ProgOOJava;

import java.util.Scanner;
public class POO_Classes_Objetos {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Digite o nome do carro: ");
            String nome = sc.nextLine();
            System.out.println("Digite o modelo do carro: ");
            String modelo = sc.nextLine();
            System.out.println("Digite o ano do carro:");
            int ano = sc.nextInt();
            
            //Declaração do objeto Carro na classe principal.
            Carro meuCarro = new Carro(nome, modelo, ano);
            
            //Exibição da função
            meuCarro.exibir();
        }
    }
}

//Criação da classe Carro, A classe é um molde/modelo dos atributos que os objetos do tipo "Carro" terão.
class Carro {
    //Propriedades do objeto Carro.
    String nome;
    String modelo;
    int ano;

    //Método Construtor: monta o objeto com base nas informações fornecidas Ex: Toyota, Corolla, 2023.
    Carro(String nome, String modelo, int ano) {
        this.nome = nome;
        this.modelo = modelo;
        this.ano = ano;
    }

    //Função para exibir as informações do método construtor.
    void exibir()
    { 
        System.out.println("\n ===== INFORMAÇÕES DO CARRO =====  \n");
        System.out.println("Nome: " + nome);
        System.out.println("Modelo : " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("========================================");
    }
}
