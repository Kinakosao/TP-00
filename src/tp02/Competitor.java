package tp02;


class Competitor{
    private String numberSign;
    private int time;
    private int score;    
    
    Competitor(int numberSign, int score, int min, int sec){
        this.numberSign="No"+numberSign;
        this.score=score;
        this.time=(min*60)+sec;
    }

    public String toString(){
        if(numberSign==null){
            return"(-invalide- , "+score+" points, "+time+" s ).";
        }
        return"( "+numberSign+", "+score+" points, "+time+" s ).";
    }
    boolean equals(Competitor other){
        if (this==other) return true;
        if (other ==null) return false;
        if (this.numberSign!=other.numberSign)return false;
        if (this.score!=other.score)return false;
        return true;
    }

    boolean isFaster(Competitor other){
        if(this.time<other.time)return true;
        return false;
    }

}