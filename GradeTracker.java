public class GradeTracker {

    public static void main(String[] args) {

        Student s1 = new Student(
            "Ali", "24P-3001",
            new double[]{80, 75, 90}
        );

        Student s2 = new Student(
            "Ahmed", "24P-3002",
            new double[]{85, 90, 95}
        );

        Student s3 = new Student(
            "Hazza", "24P-3088",
            new double[]{70, 80, 90}
        );

        System.out.println("Student Averages:");

        System.out.println(s1.name + ": " + s1.average());
        System.out.println(s2.name + ": " + s2.average());
        System.out.println(s3.name + ": " + s3.average());
    }
}
