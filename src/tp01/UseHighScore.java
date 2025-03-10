package tp01;

class UseHighScore{
    public static void main(String[] args){
        HighScore test =new HighScore();
        test.addFirstFreeSlot(new Score("Alice",300,"29/01"));
        test.addFirstFreeSlot(new Score("Bob",800,"29/01"));
        System.out.println(test);
    }
}