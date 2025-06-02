package tpQU.tp05;

public class NumberMain {
    public static void main(String[] args) {
        Tabular tab=new Tabular(7);
        Number A= NumberFactory.number(56465.2015);
        Number B = NumberFactory.number(654464.354546546546548698465487987897987987986458946798465465312);
        Number C = NumberFactory.number(5);
        Number D = NumberFactory.number(1.1);
        Number E = NumberFactory.number(50,2);
        Number F= NumberFactory.number("A");
        Number G = NumberFactory.number("55.5564654544655456");
        tab.set(0, A);
        tab.set(1, B);
        tab.set(2, C);
        tab.set(3, D);
        tab.set(4, E);
        tab.set(5,F);
        tab.set(6,G);
        System.out.println(tab);
    }
}
