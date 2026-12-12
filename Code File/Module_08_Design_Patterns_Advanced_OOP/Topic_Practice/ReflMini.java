// Problem 8.9: Reflection and Annotations Fundamentals
// Declare a @Retention(RUNTIME) @Tag annotation and read its value from a method via Reflection.

import java.lang.annotation.*;
@Retention(RetentionPolicy.RUNTIME) @interface Tag { String value(); }
public class ReflMini {
    @Tag("CRITICAL") public void job() {}
    public static void main(String[] args) throws Exception {
        Tag t = ReflMini.class.getMethod("job").getAnnotation(Tag.class);
        System.out.println("Tag: " + t.value());
    }
}
