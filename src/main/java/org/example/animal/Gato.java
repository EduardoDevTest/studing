package org.example.animal;

public class Gato extends Animal {


    public void emitirSom(){
        System.out.println("Au Au!!!");
    }
    public Gato(String name, String raca, int idade) {
        super(name, raca, idade);
    }

    public void rolaParaDireita(){
        System.out.println("Rola para o lado");
    }

}
