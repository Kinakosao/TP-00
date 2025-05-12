package tpQU.tp04;

public class Thing {
    private String name;
    private int quantity;
    private Container container;

    public Thing(String name, int quantity, Container container) {
        this.name = name;
        if(quantity> container.getCapacity()){
            this.quantity=0;
        }else{
            this.quantity=quantity;
        }
        this.container=container;
    }
    private void setQuantity(int quantity) throws ExtendedException {
        if (quantity > container.getCapacity()) {
            throw new ExtendedException();
        } else {
            this.quantity = quantity;
        }
    }
    public boolean transferToLargerContainer(Container newContainer) {
        if (this.quantity < newContainer.getCapacity()) {
            this.quantity = newContainer.getCapacity();
            return true;
        }
        return false;
    }

    boolean add(int quantity){
        try{
            setQuantity(this.quantity+quantity);
            return true;
        }catch(ExtendedException e){
            if(transferToLargerContainer(container)){
                System.out.println("Changement de contenant");
                add(quantity);
            }
            System.out.println("Aucun Container asser grand");
            return false;
        }
    }


    public String toString(){
        return "Thing [name="+this.name+", quantity="+this.quantity+", container"+this.container+"]";
    }
    public static void main(String[] args) {
        Thing ch1 = new Thing("uneThing", 3, Container.BOX);
        System.out.println(ch1);
        ch1.add(20);
        System.out.println(ch1 + "\n");
        Thing ch2 = new Thing("maThing", 12, Container.BOX);
        System.out.println(ch2);
        ch2.add(60);
        System.out.println(ch2 + "\n");
    }
}
