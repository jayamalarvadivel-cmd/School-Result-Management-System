public class Student {

    int rollNumber;
    String name;
    int tamil;
    int english;
    int maths;
    int science;
    int social;

    public Student(int rollNumber, String name,
                   int tamil, int english, int maths,
                   int science, int social) {

        this.rollNumber = rollNumber;
        this.name = name;
        this.tamil = tamil;
        this.english = english;
        this.maths = maths;
        this.science = science;
        this.social = social;
    }

    public int calculateTotal() {
        return tamil + english + maths + science + social;
    }

    public double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    public String calculateGrade() {

        double percentage = calculatePercentage();

        if (percentage >= 90)
            return "A+";
        else if (percentage >= 80)
            return "A";
        else if (percentage >= 70)
            return "B";
        else if (percentage >= 60)
            return "C";
        else if (percentage >= 50)
            return "D";
        else
            return "F";
    }
}
