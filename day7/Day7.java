package day7;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Day7 {

    public static void main(String args[]) {

        String sentence = "the cat and the dog and the bird";
        String[] words = sentence.split(" ");
        Map<String, Integer> wordCount = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            // wordCount.put(words[i], wordCount.getOrDefault(words[i], 0) + 1);
            wordCount.merge(words[i], 1, Integer::sum);
        }
        System.out.println("wordCount: " + wordCount);

        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println("word: " + entry.getKey() + ", index: " +
                    entry.getValue());
        }

        Map<Person, String> personMap = new HashMap<>();
        personMap.put(new Person("Alice"), "Student");

        System.out.println("find Alice: " + personMap.get(new Person("Alice"))); // null when Person class does not
                                                                                 // override equals and hashCode
                                                                                 // methods,
                                                                                 // but returns "Student" when Person
                                                                                 // class overrides equals and hashCode
                                                                                 // methods

        System.out.println("find Alice`: " + personMap.get("Alice"));

        List<Student> students = new ArrayList<>();
        students.add(new Student("Alice", 85));
        students.add(new Student("Bob", 90));
        students.add(new Student("Charlie", 78));
        students.add(new Student("David", 92));
        students.add(new Student("Asha", 91));

        students.sort(Comparator.comparingInt(Student::getMarks));
        for (Student student : students) {
            System.out.println("Name: " + student.getName() + ", Marks: " +
                    student.getMarks());
        }
        students.sort(Comparator.comparing(Student::getName));
        for (Student student : students) {
            System.out.println("Name: " + student.getName() + ", Marks: " +
                    student.getMarks());
        }

        List<String> names = new ArrayList<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("David");
        names.add("Bob");

        System.out.println("size of names: " + names.size());

        Set<String> uniqueNames = new HashSet<>(names);
        System.out.println("size of uniqueNames: " + uniqueNames.size());

        List.of("a", "b").add("c");
    }

}
