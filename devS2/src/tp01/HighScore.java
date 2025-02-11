class HighScore{
    Score[] top;

    HighScore(){
        this.top=new Score[100];
    }
    HighScore(int nb){
        this.top=new Score[nb];
    }

    int getNbFreeSlot(){
        int resultat=0;
        for(int i=0;i<this.top.length;i++){
            if (this.top[i]==null){
                resultat++;
            }
        }
        return resultat;
        
    }
    public String toString(){
        String resultat= "TOP SCORE:\n";
        int idx=0;
        int nbslotfree=this.getNbFreeSlot();
        int nbslotuse=this.top.length-nbslotfree;
        for(int i=0;i<nbslotuse;i++){
            resultat=resultat+this.top[i].toString()+"\n";
        }
        return resultat+"**"+nbslotfree+" free slots **";
    }

    boolean addFirstFreeSlot(Score newScore){
        if(this.getNbFreeSlot()==0){
            return false;
        }else{
            int idx=0;
            while(this.top[idx]!=null){
                idx++;
            }
            this.top[idx]=newScore;
            return true;
        }
    }

    void shifting(int idx){
        for(int i =this.top.length-2;i<idx;i++){
            this.top[i+1]=this.top[i];
        }
    }

    boolean addHighestFirst(Score newScore){
        boolean moretall=false;
        int idx=0;
        while(!moretall && idx<this.top.length){
            if(this.top[idx]==null){
                moretall=true;
            }else if(this.top[idx].score< newScore.score){
                moretall=true;
            }else{
                idx++;
            }
        }
        if(moretall){
            this.shifting(idx);
            this.top[idx]=newScore;
            return true;
        }else{
            return false;
        }
    }

    boolean addOneSlotPerPlayer(Score newScore){
        int idxfindname=0;
        boolean findname=false;
        boolean highestscore=false;
        while(!findname && idxfindname<this.top.length){
            if(this.top[idxfindname].isSamePlayer(newScore)){
                findname=true;
                if(this.top[idxfindname].isHigher(newScore)){
                    highestscore=true;
                }
            }else{
                idxfindname++;
            }
        }
        if(findname && highestscore){
            this.top[idxfindname]
        }
    }
}