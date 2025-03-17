package tpOO.tp04;

import java.util.Arrays;

public class PendingCaseQueue {
    private PendingCase[] queue;
    private int idx;
    public static int capacity = 10;

    public PendingCaseQueue() {
        this.queue = new PendingCase[capacity];
        this.idx = 0;
    }

    public void clear() {
        Arrays.fill(queue, null);
        idx = 0;
    }

    public boolean isEmpty() {
        return idx == 0;
    }

    public boolean isFull() {
        return idx == capacity;
    }

    public int size() {
        return idx;
    }

    public void addOne(PendingCase other) {
        if (!isFull()) {
            queue[idx++] = other;
        } else {
            System.out.println("La file est pleine !");
        }
    }

    public PendingCase removeOne() {
        if (isEmpty()) {
            return null;
        }
        PendingCase removed = queue[0];
        System.arraycopy(queue, 1, queue, 0, --idx);
        queue[idx] = null;
        return removed;
    }

    public String toString() {
        String resultat = "File d'attente : \n";
        for (int i = 0; i < idx; i++) {
            resultat += queue[i].toString(); 
            resultat += "\n"; 
        }
        return resultat;
    }
    
    public double getTotalAmount() {
        double total = 0;
        for (int i = 0; i < idx; i++) {
            total += queue[i].getAmount();
        }
        return total;
    }

    public void cheating(PendingCase another, int position) {
        if (!isFull() && position >= 0 && position <= idx) {
            System.arraycopy(queue, position, queue, position + 1, idx - position);
            queue[position] = another;
            idx++;
        } else {
            System.out.println("Impossible de tricher ici !");
        }
    }
}
    