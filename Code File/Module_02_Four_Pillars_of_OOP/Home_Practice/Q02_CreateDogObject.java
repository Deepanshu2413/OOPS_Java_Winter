// Module 2 — Home Practice Q2: Create a Dog Object
// CodeChef URL: https://www.codechef.com/learn/course/oops-java/HTVZVQ/problems/HDHCEH15
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

class Main {
    public static void main(String[] args) {
        Dog myDog = new Dog();
        myDog.breed = "pug";
        myDog.name = "bob";
        System.out.println("Breed: " + myDog.breed);
        System.out.println("Name: " + myDog.name);
    }
}

class Dog {
    String name;
    String breed;
}
