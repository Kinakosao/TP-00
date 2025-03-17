package tp04;
import java.util.ArrayList;

public class YearGroup {
    private ArrayList<StudentAbs> students;

    public YearGroup() {
        this.students = new ArrayList<>();
    }

    public ArrayList<StudentAbs> getStudents() {
        return this.students;
    }

    public void setStudents(ArrayList<StudentAbs> students) {
        this.students = students;
    }

    public void addStudent(StudentAbs other) {
        this.students.add(other);
    }

    public void addStudent(ArrayList<StudentAbs> others) {
        this.students.addAll(others);
    }

    public void addGrades(double[] aTest) {
        for (int i = 0; i < students.size(); i++) {
            students.get(i).addGrade(aTest[i]);
        }
    }
    public void validation(int thresholdAbs, int thresholdAvg) {
        System.out.println("Étudiants ayant validé leur année :");
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getNbAbscence() < thresholdAbs && students.get(i).getAverage() >= thresholdAvg) {
                System.out.println(students.get(i));
                }
            }
        }

}
