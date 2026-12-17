```java
public class ComparatorVsComparable {

    public static void main(String[] args) {
        java.util.List<Person> people = new java.util.ArrayList<>();
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 25));
        people.add(new Person("Charlie", 35));

        java.util.Collections.sort(people);
        java.util.Collections.sort(people, new PersonNameComparator());
    }

    static class Person implements Comparable<Person> {
        private String name;
        private int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public int compareTo(Person other) {
            return Integer.compare(this.age, other.age);
        }
    }

    static class PersonNameComparator implements java.util.Comparator<Person> {
        @Override
        public int compare(Person p1, Person p2) {
            return p1.name.compareTo(p2.name);
        }
    }
}
```