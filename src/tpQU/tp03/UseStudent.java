public class UseStudent{
    public static void main(String[] args) {
        Person a=new Person("Alice","A");
        Student1 b=new Student1("Bruno","B");
        Student2 c= new Student2("Clement","C");
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        StudentBUT1 d = new StudentBUT1("Didier", "D");
        StudentBUT2 e = new StudentBUT2("Enigma", "E");
        System.out.println(d);
        System.out.println(e);
    }
}