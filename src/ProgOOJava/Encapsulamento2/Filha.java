package Encapsulamento2;
public class Filha extends Exemplo {
    public void Testar()
    {
        System.out.println("===== TESTANDO EM SUBCLASSE =====");
        System.out.println(publico);
        //System.out.println(atributo); Default não retorna nada.
        System.out.println(atributoprotegido);
        // System.out.println(atributoPrivado); Por ser privado NÃO É POSSIVEL IMPRMIR;
        
    }
}

