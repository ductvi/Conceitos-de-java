package HerancaMultiplaPacote;

public class ProgramaHerancaMultipla {
    public static void main(String[] args) {
        //Mesmo não havendo nada na classe, ela herda os dados de Pai e Mãe, 
        // por isso quando o chamamos conseguimos obter dados e funcoes da 
        // classe pai e mae mesmo que ela não esteja sendo chamada diretamente.
        Filho dadosfilho = new Filho();
        dadosfilho.imprimircasapai();
        dadosfilho.imprimirCasaMae();
    }
}

