class NDicePlayerGame{
    DicePlayer[] totalPlayer;

    public NDicePlayerGame(int nbPlayer){
        this.totalPlayer=new DicePlayer[nbPlayer];
        for(int i=0;i<nbPlayer;i++){
            totalPlayer[i]=new DicePlayer(Integer.toString(i));
        }
    }

    void play(Dice aDice, int objective){
        Dice dice=new Dice(6);
        for(int i=0;i<this.totalPlayer.length;i++){
            this.totalPlayer[i].playUntil(dice,objective);
        }
    }

    DicePlayer[] getWinners(){
        
    }

}