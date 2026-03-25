package Heranca;
public class ProgramaHeranca {
    public static void main(String[] args) {
      //Declaração do objeto da classe AlunoEscolaFilho.
      AlunoEscolaFilho dadosEscolaFilho = new AlunoEscolaFilho();
      //Exibe os dados da escola filho que recebeu os atributos da classe Pai.
      dadosEscolaFilho.imprimirNaTela();

      //Exibição dos dados de AlunoEscolaNeto que também recebeu atributos da classe Pai.
      AlunoEscolaNeto dadosNeto = new AlunoEscolaNeto();
      dadosNeto.imprimirNaTela();

      //Inserção de dados por meio da main.
      dadosNeto.codigo = 3;
      dadosNeto.nome = "Nicolly";
      dadosNeto.genero = "Feminino";
      dadosNeto.idade = 17;
      dadosNeto.imprimirNaTela();

    }
}

