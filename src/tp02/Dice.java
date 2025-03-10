package tp02;

import java.util.Random; 

class Dice{
    private int numberSides;
    private Random rand;
    private int value;


    public Dice(int numberSides){
        if(numberSides>0)this.numberSides=numberSides;
        else this.numberSides=1;
    }

    void roll(){
        this.rand=new Random();
        this.value = (this.rand.nextInt(numberSides))+1;
    }

    public int getValue(){
        return this.value;
    }

    public String toString(){
        return("valeur du dé : "+value);
    }
}