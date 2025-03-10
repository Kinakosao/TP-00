package tp01;

class UseHighScore2{
    public static void main(String[] args){
        int param = Integer.parseInt("110");
        HighScore test =new HighScore(param);
        test.addFirstFreeSlot(new Score("Alice",300,"29/01"));
        test.addFirstFreeSlot(new Score("Bob",800,"29/01"));
        test.addFirstFreeSlot(new Score("Alice",42,"30/01"));
        test.addFirstFreeSlot(new Score("Alice",650,"31/01"));
        System.out.println(test);
    }
}