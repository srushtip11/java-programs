import java.util.ArrayList;

public class Student extends Person {

    private int rollNo;
    private ArrayList<Subject> subjects;

    public Student(int rollNo, String name) {
        super(name);
        this.rollNo = rollNo;
        subjects = new ArrayList<Subject>();
    }

    public int getRollNo() {
        return rollNo;
    }

    public void addSubject(Subject subject) {
        subjects.add(subject);
    }

    public ArrayList<Subject> getSubjects() {
        return subjects;
    }
}
