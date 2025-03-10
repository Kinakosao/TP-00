package tp02;

public class UseCompetitor {
	public static void main(String[] args) {
		Competitor[] comp=new Competitor[100];
		comp[0]=new Competitor(1,45,15,20);
		comp[1]=new Competitor(2,32,12,45);
		comp[2]=new Competitor(5,12,13,59);
		comp[3]=new Competitor(12,12,15,70);
		comp[4]=new Competitor(32,75,15,20);
		for(int i =0;i<5;i++){
			if(comp[i].isFaster(new Competitor(7,42,13,50))){
			System.out.println(comp[i]);
			}
		}
	}
}