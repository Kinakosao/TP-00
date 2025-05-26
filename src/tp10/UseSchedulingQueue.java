package tp10;



public class UseSchedulingQueue {
    
    public static void main(String[] args) {
        Task first1 = new Task("Finir le tp",15 );
        Task second1= new Task("finir tache 1 ",15);
        Task third1= new Task("vraiment finir la tache 2",15);
        SchedulingQueue tmp = new SchedulingQueue();
        tmp.addElement(first1);
        tmp.addElement(second1);
        tmp.addElement(third1);
        Book first2=new Book("Anonyme","SAE for the noob", 2000);
        Book second2= new Book("The author","Le BUT qui redouble",2006);
        Book third2=new Book("l'autrice","l'informatique au premier plan",2025);
        SchedulingQueue tmp2= new SchedulingQueue();
        tmp2.addElement(first2);
        tmp2.addElement(second2);
        tmp2.addElement(third2);
        System.out.println(tmp);
        System.out.println(tmp2);

    }
}
