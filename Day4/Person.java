package day4;

public class Person {
    private String name;

    Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String describe() {
        return "Person: " + name;
    }

    @Override
    public String toString() {
        return "Person{name=" + name + "}";
    }
}
