package tp01;

class UseHighScore3{
    public static void main(String[] args){
        HighScore test =new HighScore(3);
        test.addHighestFirst(new Score("Alice",300,"29/01"));
        test.addHighestFirst(new Score("Bob",800,"29/01"));
        test.addHighestFirst(new Score("Carl",750,"30/01"));
        test.addHighestFirst(new Score("Alice",650,"31/01"));
        test.addHighestFirst(new Score("Bob",430,"31/01"));
        System.out.println(test);
    }
}