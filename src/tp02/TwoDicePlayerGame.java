package tp02;

class TwoDicePlayerGame{
    DicePlayer first;
    DicePlayer second;

    public TwoDicePlayerGame(DicePlayer first, DicePlayer second){
        this.first=first;
        this.second=second;
    }
    
    void play(Dice aDice, int objective){
        this.first.playUntil(aDice,objective);
        this.second.playUntil(aDice,objective);
    }

    DicePlayer getWinner(){
        if (this.first.isWinner(this.second)) return this.first;
        return this.second;
    }
    
    public static void main(String[] args){
        TwoDicePlayerGame play2player=new TwoDicePlayerGame(new DicePlayer("Tester1"),new DicePlayer("Tester2"));
        Dice dice=new Dice(6);
        play2player.play(dice,21);
        DicePlayer winner =play2player.getWinner();
        System.out.println("the winner is "+winner.getName());
    }
}