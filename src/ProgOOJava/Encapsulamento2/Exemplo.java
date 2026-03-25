package Encapsulamento2;

public class Exemplo {
    private String atributoPrivado = "Sou PRIVATE";
    String atributo = "Sou DEFAULT";
    protected String atributoprotegido = "Sou PROTEGIDO";
    public String publico = "Sou PUBLIC!";
    public void mostrar()
    {
        System.out.println(atributoPrivado);
        System.out.println(atributo);
        System.out.println(atributoprotegido);
        System.out.println(publico);
    }
}

