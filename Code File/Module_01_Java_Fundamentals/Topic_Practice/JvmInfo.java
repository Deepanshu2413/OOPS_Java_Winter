// Problem 1.2: Java Architecture: JDK, JRE and JVM
// Write a program that queries System properties to print the running JVM vendor, Java runtime version, and OS architecture.

public class JvmInfo {
    public static void main(String[] args) {
        System.out.println("Java Version : " + System.getProperty("java.version"));
        System.out.println("JVM Vendor   : " + System.getProperty("java.vm.vendor"));
        System.out.println("OS & Arch    : " + System.getProperty("os.name") + " / " + System.getProperty("os.arch"));
    }
}
