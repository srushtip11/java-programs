public class Result implements ResultCalculator {

    private Student student;

    public Result(Student student) {
        this.student = student;
    }

    public int calculateTotal() {
        int total = 0;

        for (Subject subject : student.getSubjects()) {
            total += subject.getMarks();
        }

        return total;
    }

    public double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    public String calculateGrade() {
        if (!isPass()) {
            return "F";
        }

        double percentage = calculatePercentage();

        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";

        return "E";
    }

    public boolean isPass() {
        for (Subject subject : student.getSubjects()) {
            if (subject.getMarks() < 35) {
                return false;
            }
        }

        return true;
    }

    public Student getStudent() {
        return student;
    }
}
