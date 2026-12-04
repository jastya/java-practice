package day4;

public class Student extends Person {
    private String course;

    Student(String name, String course) {
        super(name);
        this.course = course;
    }

    @Override
    public String describe() {
        return "Student: " + getName() + ", Course: " + course;
    }

    @Override
    public String toString() {
        return "Student{name=" + getName() + ", course=" + course + "}";
    }
}
