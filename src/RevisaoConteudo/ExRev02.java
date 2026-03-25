package RevisaoConteudo;
public class ExRev02 {
    public static void main(String[] args) {
        for(int i = 1; i <= 20; i++){

            //Se i não for múltiplo de 2, pule o numero e continue o programa.
            if(i % 2 != 0){
                continue;
            }         
            System.out.println("Número" + i);
        }

    }
}

