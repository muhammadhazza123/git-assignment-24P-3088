public class Student {

    String name;
    String rollNumber;
    double[] marks;

    public Student(String name, String rollNumber, double[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public double average() {

        double total = 0;

        for (int i = 0; i < marks.length; i++) {
            total += marks[i];
        }

        return total / marks.length;
    }
}
public String grade() {

    double avg = average();

    if (avg >= 85) {
        return "A";
    }
    else if (avg >= 80) {
        return "B";
    }
    else if (avg >= 70) {
        return "C";
    }
    else {
        return "F";
    }
}