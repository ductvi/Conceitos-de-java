/* =======================================
    @Override é uma anotação para REDEFINIR
    (sobrescrever) um método que já existe 
    na classe Pai, isso garante que o método 
    da subclasse substitua o da superclasse.

    Serve para:

    Clareza -> Explicito que estamos sobrescreve-
    ndo um método.
    Segurança -> O compilador confere se realmente
    existe o método na superclasse.
    Polimorfismo -> dependendo do Objeto, um mesmo
    método pode ter respostas dierentes.
   =======================================
*/

public class Main {
    public static void main(String[] args) {
        Animal a = new Animal();
        Animal c = new Cachorro();
        Animal g = new Gato();

        System.out.println("=== TESTANDO POLIMORFISMO COM OVERRIDE ===");
        a.emitirSom();
        c.emitirSom();
        g.emitirSom();
    }
}
