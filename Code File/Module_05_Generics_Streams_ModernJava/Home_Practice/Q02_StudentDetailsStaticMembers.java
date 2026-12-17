// Module 5 — Home Practice Q2: Student Details with Static Members
// CodeChef URL: https://www.codechef.com/learn/course/oops-java/BZGBSV/problems/CDNFAR03
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

class Codechef {
    public static void main(String[] args) {
        Student s1 = new Student("Alice");
        Student s2 = new Student("Bob");
        s1.display();
        s2.display();
        Student.setSchoolName("Sunrise Academy");
        s1.display();
        s2.display();
    }
}

class Student {
    private static String schoolName = "Greenwood High";
    private final String name;

    public Student(String name) {
        this.name = name;
    }

    public static void setSchoolName(String newName) {
        schoolName = newName;
    }

    public void display() {
        System.out.println(name + " studies at " + schoolName);
    }
}
