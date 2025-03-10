package tp03;
import java.time.LocalDate;


public class Task {
    private int idTask;
    private LocalDate creationDate;
    private LocalDate deadline;
    private TaskStatus state;
    private String description;
    private int duration;
    private static int count = 0;

    public Task(String description, int duration) {
        this.description=description;
        this.duration=duration;
        this.creationDate=LocalDate.now();
        this.deadline=creationDate.plusDays(10);
        this.state=TaskStatus.TODO;
        this.idTask = ++count;
    }

    public Task(String description, LocalDate creationDate, LocalDate deadline, int duration) {
        this.description=description;
        this.creationDate=creationDate;
        this.deadline=deadline;
        this.duration=duration;
        this.state=TaskStatus.TODO;
        this.idTask = ++count;
    }


    public String toString() {
        return "T" + idTask + " = " + description + " : " + state + " (" + duration + "): " + deadline;
    }

    
    public void changeStatus() {
        TaskStatus[] statuses = TaskStatus.values();
        this.state = statuses[this.state.ordinal() + 1];
    }
    

    public void changeStatus(TaskStatus st) {
        this.state = st;
    }

    public boolean isLate() {
        return !state.equals(TaskStatus.FINISHED) && LocalDate.now().isAfter(deadline);
    }

    public void delay(int nbDays) {
        this.deadline = this.deadline.plusDays(nbDays);
    }

    
}

