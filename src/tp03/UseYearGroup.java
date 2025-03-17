public class UseYearGroup {
    public static void main(String[] args) {
        StudentAbs A = new StudentAbs("Alice", "A", new double[]{15, 14, 16}, 2);
        StudentAbs B = new StudentAbs("Bruno", "B", new double[]{10, 12, 11}, 3);
        StudentAbs C = new StudentAbs("Clara", "C", new double[]{8, 9, 7}, 5);
        StudentAbs D = new StudentAbs("David", "D", new double[]{5, 4, 6}, 10);
        YearGroup promo = new YearGroup();
        promo.addStudent(A);
        promo.addStudent(B);
        promo.addStudent(C);
        promo.addStudent(D);
        promo.addGrades(new double[]{14, 12, 8, 5});
        promo.validation(5, 10);
    }
}
