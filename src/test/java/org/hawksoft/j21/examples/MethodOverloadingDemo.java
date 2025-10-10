package org.hawksoft.j21.examples;

// Topic C: Method overloading and var-args

public class MethodOverloadingDemo {
    // Method overloading - same name, different parameters
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Var-args method (variable number of arguments)
    public int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    public static void main(String[] args) {
        MethodOverloadingDemo demo = new MethodOverloadingDemo();

        // Method overloading examples
        System.out.println("add(5, 10): " + demo.add(5, 10));         // Calls add(int, int)
        System.out.println("add(5.5, 10.5): " + demo.add(5.5, 10.5));     // Calls add(double, double)
        System.out.println("add(5, 10, 15): " + demo.add(5, 10, 15));     // Calls add(int, int, int)

        // Var-args examples
        System.out.println("sum(): " + demo.sum());              // 0 arguments
        System.out.println("sum(5): " + demo.sum(5));             // 1 argument
        System.out.println("sum(5, 10, 15, 20): " + demo.sum(5, 10, 15, 20)); // 4 arguments
        
        // Additional examples to demonstrate var-args flexibility
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("sum(numbers): " + demo.sum(numbers));  // Passing an array
        
        // Demonstrate method selection based on best match
        System.out.println("\nMethod selection examples:");
        demo.showMethodSelection();
    }
    
    // Additional method to demonstrate method selection rules
    private void showMethodSelection() {
        // When exact match is available
        System.out.println("Calling add(10, 20): " + add(10, 20));  // Calls add(int, int)
        
        // Widening primitive conversion
        System.out.println("Calling add(10, 20L): " + add(10, 20L));  // Calls add(double, double) after widening int to double
        
        // Autoboxing not preferred over widening
        System.out.println("Calling add(10.5, 20): " + add(10.5, 20));  // Calls add(double, double), int widened to double
        
        // Var-args is least preferred
        System.out.println("Calling sum(10): " + sum(10));  // Calls sum(int...) as last resort
    }
}