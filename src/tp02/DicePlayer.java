package tp02;
class DicePlayer{
    private String name;
    private int nbDiceRolls;
    private int totalValue;

    String getName(){
        return this.name;
    }
    int getNbDiceRolls(){
        return this.nbDiceRolls;
    }
    int getTotalValue(){
        return this.totalValue;
    }

    public DicePlayer(String name){
        this.name=name;
    }

    public String toString(){
        return name+": "+totalValue+" points en "+nbDiceRolls+" coups.";
    }
    
    void play(Dice aDice){
        this.nbDiceRolls++;
        aDice.roll();
        this.totalValue=this.totalValue+aDice.getValue();
        System.out.println(aDice);
        }

    void playUntil(Dice aDice, int objective){
        while(this.totalValue<objective){
            this.play(aDice);
        }
        System.out.println(this);
    }
    boolean isWinner(DicePlayer other){
        if(this.nbDiceRolls<other.nbDiceRolls) return true;
        if(this.nbDiceRolls==other.nbDiceRolls) return this.totalValue>other.totalValue;
        return false;
    }

    int compareNbDiceRolls(DicePlayer other){
        if(this.nbDiceRolls<other.nbDiceRolls)return this.nbDiceRolls;
        return other.nbDiceRolls; 
    }
}