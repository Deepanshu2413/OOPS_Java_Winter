// Problem 9.3: Class Loader Delegation Model
// Print the Bootstrap (null), Platform, and Application ClassLoaders using getClassLoader().

public class LoaderHierarchy {
    public static void main(String[] args) {
        ClassLoader app = LoaderHierarchy.class.getClassLoader();
        System.out.println("Bootstrap: " + String.class.getClassLoader());
        System.out.println("App: " + app + " | Parent: " + app.getParent());
    }
}
