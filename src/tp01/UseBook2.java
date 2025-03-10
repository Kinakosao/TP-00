package tp01;
class UseBook2{
    public static void main(String[] args){
        Book[] test=new Book[]{
        new Book("test","test",166),
        new Book("je","sais",25),
        new Book("pierre","le compte de menthe et critaux",2024),
        new Book("M.Mattieu","la bdd pour les nul",19),
        new Book("retest","retest",1666)
        };
        int idx=0;
        for(int i =1; i<test.length;i++){
            if(test[idx].isOldest(test[i])){
                idx=i;
            }
        }
        System.out.println(test[idx]);
    }
}