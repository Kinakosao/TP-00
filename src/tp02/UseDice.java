package tp02;

class UseDice{
    public static void main(String[] args){
        Dice dice=new Dice(6);
        Dice dice2=new Dice(10);
        for(int i=0;i<21;i++){
            dice.roll();
            System.out.println(dice);
        }
        for(int i=0;i<21;i++){
            dice2.roll();
            System.out.println(dice2);
        }
    }

}