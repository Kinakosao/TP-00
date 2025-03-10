package tpQU.tp02;

import java.time.LocalDate;

import tpOO.tp03.Task;
import tpOO.tp03.ToDoList;

public class Event {
    private String label;
    private String place;
    private LocalDate start;
    private LocalDate end;
    private ToDoList tasks;

    public Event(String label, String place, LocalDate start, LocalDate end, ToDoList tasks) {
        if(start.isAfter(end)){
            this.label = label;
            this.place = place;
            this.start=start;
            this.end=start;
            this.tasks=tasks;
            
        }else{
            this.label = label;
            this.place = place;
            this.start = start;
            this.end = end;
            this.tasks = tasks;
        }
    }
    public Event(String label, String place, LocalDate start, LocalDate end) {
        this(label, place,start,end,new ToDoList())
    }
    public Event(String label, String place, LocalDate start) {
        this(label,place, start, start.plusDays(1))
    }
    public Event(String label, String place) {
        this(label,place,LocalDate.now());
    }


    public String getLabel() {
        return label;
    }
    public void setLabel(String label) {
        this.label = label;
    }
    public String getPlace() {
        return place;
    }
    public void setPlace(String place) {
        this.place = place;
    }
    public LocalDate getStart() {
        return start;
    }
    public void setStart(LocalDate start) {
        this.start = start;
    }
    public LocalDate getEnd() {
        return end;
    }
    public void setEnd(LocalDate end) {
        this.end = end;
    }
    public ToDoList getTasks() {
        return tasks;
    }
    public void setTasks(ToDoList tasks) {
        this.tasks = tasks;
    }
    
    public String toString() {
        return  label + " - " + place + ": \t "+ start.toString() + " -> " + end.toString(); 
    }

    public void addTask(Task aTask){
        this.tasks.addTask(aTask);
    } 

    public void removeTask(int idx){
        this.tasks.removeTask(idx);
    }

    public Task[] getChores(){
        return this.tasks.getChores();
    }

    public int getNbTasks(){
        return this.tasks.getNbTasks();
    }

    public boolean overlap(Event evt){
        if(evt.end.isBefore(this.start))return false;
        if(this.end.isBefore(evt.start))return false;
        return true;
    }
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Event other = (Event) obj;
        if (label == null) {
            if (other.label != null)
                return false;
        } else if (!label.equals(other.label))
            return false;
        if (place == null) {
            if (other.place != null)
                return false;
        } else if (!place.equals(other.place))
            return false;
        if (start == null) {
            if (other.start != null)
                return false;
        } else if (!start.equals(other.start))
            return false;
        if (end == null) {
            if (other.end != null)
                return false;
        } else if (!end.equals(other.end))
            return false;
        return true;
    }

}
