public class GradeTracker {
    public static void main(String[] args) {

        Student s1 = new Student(
            "Ali", "101", new double[]{85, 90, 80}
        );

        Student s2 = new Student(
            "Ahmed", "102", new double[]{75, 80, 85}
        );

        Student s3 = new Student(
            "Hamza", "103", new double[]{65, 70, 75}
        );

        Student[] students = {s1, s2, s3};

        for (Student s : students) {
            System.out.println(
                s.name + " - Average: " + s.average()
            );
        }
    }
}
