package tp10;

public class Task implements IPriority {
    int priority;
    String label;

    public Task(String label, int priority){
        this.priority=priority;
        this.label=label;
    }

    @Override
    public int getPriority() {
        return this.priority;
    }
    public String getLabel(){
        return this.label;
    }
    public void setLabel(String label){
        this.label=label;
    }
    public String toString(){
        return ""+this.getClass()+":"+this.label+"("+this.priority+")";
    }

}
