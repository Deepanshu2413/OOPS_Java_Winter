import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lab02_WrappersAndDeepCopy {

    static class Address {
        String city;

        Address(String city) {
            this.city = city;
        }
    }

    static class StudentProfile implements Cloneable {
        String name;
        Address address;
        List<String> skills;

        StudentProfile(String name, Address address, List<String> skills) {
            this.name = name;
            this.address = address;
            this.skills = new ArrayList<>(skills);
        }

        // Deep copy constructor
        StudentProfile(StudentProfile other) {
            this.name = other.name;
            this.address = new Address(other.address.city);
            this.skills = new ArrayList<>(other.skills);
        }

        @Override
        protected Object clone() throws CloneNotSupportedException {
            return super.clone(); // Intentional shallow copy for demonstration
        }
    }

    public static final class Course {
        private final String title;
        private final List<String> topics;

        public Course(String title, List<String> topics) {
            this.title = title;
            this.topics = new ArrayList<>(topics);
        }

        public String getTitle() { return title; }
        public List<String> getTopics() { return Collections.unmodifiableList(topics); }
    }

    public static void main(String[] args) throws CloneNotSupportedException {
        System.out.println("=== 1. Integer Cache & Autoboxing ===");
        Integer a = 127, b = 127;
        Integer c = 128, d = 128;
        System.out.println("127 == 127 (cached)    : " + (a == b));
        System.out.println("128 == 128 (uncached)  : " + (c == d));
        System.out.println("128.equals(128)        : " + c.equals(d));

        Integer maybeNull = null;
        int safeValue = (maybeNull != null) ? maybeNull : 0; // avoids NPE
        System.out.println("Safe unboxed value     : " + safeValue);

        List<Integer> nums = new ArrayList<>(List.of(10, 5, 20, 30));
        nums.remove(Integer.valueOf(5)); // removes value 5, not index 5!
        System.out.println("After remove(Integer(5)): " + nums);

        System.out.println("\n=== 2. Shallow Copy vs Deep Copy ===");
        StudentProfile original = new StudentProfile("Asha", new Address("Pune"), List.of("Java", "SQL"));

        StudentProfile shallow = (StudentProfile) original.clone();
        shallow.address.city = "Delhi"; // mutates original.address.city too!
        System.out.println("After shallow copy edit -> original city: " + original.address.city);

        StudentProfile deep = new StudentProfile(original);
        deep.address.city = "Mumbai";
        deep.skills.add("Docker");
        System.out.println("After deep copy edit    -> original city: " + original.address.city
                + ", deep city: " + deep.address.city);
        System.out.println("Original skills: " + original.skills + " | Deep skills: " + deep.skills);

        System.out.println("\n=== 3. Immutable Course ===");
        List<String> inputTopics = new ArrayList<>(List.of("OOP", "Streams"));
        Course course = new Course("Advanced Java", inputTopics);
        inputTopics.add("Injected");
        System.out.println("Course topics: " + course.getTopics());
        try {
            course.getTopics().add("Fail");
        } catch (UnsupportedOperationException ex) {
            System.out.println("Blocked external list mutation: " + ex.getClass().getSimpleName());
        }
    }
}

