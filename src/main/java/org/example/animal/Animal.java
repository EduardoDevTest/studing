package org.example.animal;

public class Animal {
    protected String name;
    protected int idade;
    protected String raca;

    public Animal(String name, String raca, int idade) {
        this.name = name;
        this.raca = raca;
        this.idade = idade;
    }

    public void emitirSom() {
        System.out.println("o cachorro esta em silencio");

    }

    public void dormindo() {
        System.out.println("o cachorro ja esta dorminado");

    }


    public void acordado() {
        System.out.println("o cachorro esta acordado ");

    }

    // GETTERS
    public String getName() {
        return name;
    }

    public String getRaca(){
        return raca;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }
}


