package tp03;

public class Card{

    private Color color;
    private Rank rank; 

    public Card(Color color,Rank rank){
        this.color=color;
        this.rank=rank;
    }
    
    public Card(String color, String rank){
        this.color = Color.valueOf(color.toUpperCase());
        this.rank = Rank.valueOf(rank.toUpperCase());
    }

    public Color getColor(){
        return this.color;
    }
    public Rank getRank(){
        return this.rank;
    }
    public boolean equals(Card other){
        if(this == other)return true;
        if (other == null) return false;
        if (this.color!=other.color)return false;
        if (this.rank!=other.rank)return false;
        return true;
    }

    public String toString(){
        return rank+" of "+color;
    }

}