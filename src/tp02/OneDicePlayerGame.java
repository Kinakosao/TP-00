
package tp02;
public class OneDicePlayerGame{
    public static void main(String[] args){
        Dice dice=new Dice(6);
        DicePlayer player=new DicePlayer("Tester1");
        player.playUntil(dice,20);
        }
}