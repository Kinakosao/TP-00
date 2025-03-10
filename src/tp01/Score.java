package tp01;

class Score{
    String name;
    int score;
    String timestamp;

    Score(String a, int b, String c){
        this.name= a;
        this.score=b;
        this.timestamp=c;
    }
    public String toString(){
        return "("+timestamp+")"+name+"="+score ;
    }
    boolean isSamePlayer(Score other){
        if(this.name.equals(other.name)){
            return true;
        }else{
            return false;
        }
    }

    boolean isHigher(Score other){
        if(this.score<other.score){
            return true;
        }else{
            return false;
        }
    }
}