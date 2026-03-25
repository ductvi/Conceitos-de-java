package DoWhilePastas;
public class ExDo2 {
    public static void main(String[] args) {
        int i = 0;
        do{
            if (i % 2 == 0){
                System.out.println("Contador: " + i);
            }
            i++;
        } while(i < 51);
    }
}
