/*
 * TOPIC: Nested Classes
 * DEFINITION: A nested class is a class written inside another class.
 *   - The class that holds the other class is the OUTER class.
 *   - The class written inside is the INNER (nested) class.
 * WHY: It groups classes that belong together, so the code is easier to read.
 */

// Outer class
class OuterClass {
    int x = 10;              // attribute of the outer class

    // Inner class (written inside the outer class)
    class InnerClass {
        int y = 5;           // attribute of the inner class
    }
}

public class L14_NestedClasses {
    public static void main(String[] args) {
        // Step 1: create an object of the OUTER class
        OuterClass myOuter = new OuterClass();

        // Step 2: use the outer object to create the INNER object
        OuterClass.InnerClass myInner = myOuter.new InnerClass();

        // Use values from both objects: 5 + 10 = 15
        System.out.println(myInner.y + myOuter.x);
    }
}
