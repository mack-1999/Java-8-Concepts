class MathUtil {
    
    int value; // Non-static member
    static int staticValue; // Static member

    //Inner Class
    public static class Geometry {
        public static double calculateArea(double radius) {

            //! value = 10; Error: Cannot access non-static member from static context
            staticValue = 20; // Allowed: Can access static member

            return Math.PI * radius * radius;
        }
    }
}

public class StaticClass {
    public static void main(String[] args) {
        double area = MathUtil.Geometry.calculateArea(2);
        System.out.println("Area: " + area);
    }
}

/*
> Static Inner Class:
- A static inner class is a nested class that is declared static. 
- It can be accessed without creating an instance of the outer class.
- It can only access static members of the outer class.
*/