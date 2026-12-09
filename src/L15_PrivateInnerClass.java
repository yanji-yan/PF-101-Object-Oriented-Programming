/*
 * TOPIC: Private Inner Class
 * DEFINITION: An inner class can be marked private so that ONLY the outer class
 *             can use it. Outside classes cannot see or create it.
 */

class PrivateOuter {
    int x = 10;

    // private = hidden from other classes
    private class InnerClass {
        int y = 5;
    }

    // The outer class CAN use its own private inner class
    public int sumFromInside() {
        InnerClass inner = new InnerClass(); // allowed (we are inside PrivateOuter)
        return inner.y + x;
    }
}

public class L15_PrivateInnerClass {
    public static void main(String[] args) {
        PrivateOuter myOuter = new PrivateOuter();

        // This line gives an ERROR: "InnerClass has private access in PrivateOuter"
        // PrivateOuter.InnerClass myInner = myOuter.new InnerClass();

        // Correct way: ask the outer class to do the work
        System.out.println(myOuter.sumFromInside()); // 15
    }
}
