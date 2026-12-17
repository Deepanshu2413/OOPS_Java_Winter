// Module 2 — Home Practice Q3: Dog Class with Getters
// CodeChef URL: https://www.codechef.com/learn/course/oops-java/TLBFQE/problems/UKORHI19
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

class Dog {
    private String name;
    private String breed;
    private int age;

    public Dog(String name, String breed, int age) {
        this.name = name;
        this.breed = breed;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getBreed() {
        return breed;
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {
        Dog myDog = new Dog("Buddy", "Golden Retriever", 3);
        System.out.println("Name: " + myDog.getName());
        System.out.println("Breed: " + myDog.getBreed());
        System.out.println("Age: " + myDog.getAge());
    }
}
