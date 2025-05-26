package tp10;

import java.util.LinkedList;
import java.util.Queue;

public class SchedulingQueue<T> implements IScheduler<T> {
    protected LinkedList<T> theQueue;    
    public static int queueCounter = 1;


    public SchedulingQueue() {
        this.theQueue = new LinkedList<T>();
    }
    public SchedulingQueue(LinkedList<T> theQueue){
        this.theQueue = theQueue;
        SchedulingQueue.queueCounter=queueCounter++;
    }

    public int getID(){
        return this.queueCounter;
    }
    public String toString() {
    String result = "Queue" + queueCounter + " -> [";
    for (int i = 0; i < theQueue.size(); i++) {
        result += theQueue.get(i).toString();
        if (i < theQueue.size() - 1) {
            result += ", ";
        }
    }

    result += "]";
    return result;
}
    

    public void addElement(T element){
        theQueue.addLast(element);
    }
    public int size(){
        return theQueue.size();
    }
    public boolean isEmpty(){
        return theQueue.isEmpty();
    }
    public T highestPriority(){
        return  theQueue.poll();
    }

    

}
