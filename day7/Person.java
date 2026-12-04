package day7;

public class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Person))
            return false;
        Person other = (Person) o;
        return java.util.Objects.equals(this.name, other.name);
    }

    // @Override
    // public int hashCode() {
    // return java.util.Objects.hash(name);
    // }
}
