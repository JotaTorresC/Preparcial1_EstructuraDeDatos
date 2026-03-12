package org.example.Ejercicio6;

public class Objeto implements Comparable<Objeto>{
    public int valor;

    public Objeto(int valor){
        this.valor = valor;
    }

    public int getValor(){
        return valor;
    }

    public void setValor(int valor){
        this.valor = valor;
    }

    @Override
    public int compareTo(Objeto o) {
      return valor - o.valor;
    }

}
