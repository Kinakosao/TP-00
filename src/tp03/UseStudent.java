package tp04;


class UseStudent{
    public static void main(String[] args){
        Student A=new Student("Mano","Lemaire",new double[]{13.5,10.0,0});
        Student B=new Student("Thibaut","Demaret",new double[]{0.0,0.5,0.01});
        Student C=new Student("Jonas","Facon",new double[]{20.0,20.0,20.0});
        Student D=new Student("Jonas","Facon",new double[]{20.0,20.0,20.0});
        System.out.println(A);
        System.out.println(B);
        System.out.println(C);
        if(D.equals(C)){
            System.out.println(D);
        }
    }


}