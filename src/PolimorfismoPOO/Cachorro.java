class Cachorro extends Animal {
    //subescrever em um metodo ja existente.
    @Override
    public void emitirSom()
    {
        System.out.println("O Cachorro late: AU! AU!");
    }
}

class Gato extends Animal{
    @Override
    public void emitirSom()
    {
        System.out.println("O Gato mia: MIAAAAAU!");
    }
}