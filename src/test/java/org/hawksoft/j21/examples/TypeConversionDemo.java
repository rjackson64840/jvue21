package org.hawksoft.j21.examples;

/**
 * Demonstrates type conversions and casting in Java.
 * This example covers widening/narrowing conversions, reference type casting,
 * autoboxing/unboxing, string conversions, and common gotchas.
 */
public class TypeConversionDemo {
    public static void main(String[] args) {
        // Implicit widening conversions
        demonstrateWideningConversions();

        // Explicit narrowing conversions (casting)
        demonstrateNarrowingConversions();

        // Reference type casting
        demonstrateReferenceTypeCasting();

        // Autoboxing and unboxing conversions
        demonstrateAutoboxingConversions();

        // String conversions
        demonstrateStringConversions();

        // Common gotchas and edge cases
        demonstrateGotchas();
    }

    private static void demonstrateWideningConversions() {
        System.out.println("\n=== Widening Primitive Conversions (Implicit) ===");
        // Widening conversions happen automatically (implicit)
        // byte → short → int → long → float → double
        // char → int → long → float → double

        byte byteValue = 100;
        short shortValue = byteValue;  // byte to short
        int intValue = shortValue;     // short to int
        long longValue = intValue;     // int to long
        float floatValue = longValue;  // long to float
        double doubleValue = floatValue; // float to double

        System.out.println("Byte value: " + byteValue);
        System.out.println("After widening to short: " + shortValue);
        System.out.println("After widening to int: " + intValue);
        System.out.println("After widening to long: " + longValue);
        System.out.println("After widening to float: " + floatValue);
        System.out.println("After widening to double: " + doubleValue);

        // char to int (widening)
        char charValue = 'A';
        int charToInt = charValue;  // char to int
        System.out.println("Char 'A' to int: " + charToInt);

        // Widening in expressions
        byte b1 = 10;
        byte b2 = 20;
        // byte sum = b1 + b2;  // Compile error: b1 + b2 is promoted to int
        int sum = b1 + b2;      // This works because result is int
        System.out.println("Sum of bytes (as int): " + sum);
    }

    private static void demonstrateNarrowingConversions() {
        System.out.println("\n=== Narrowing Primitive Conversions (Explicit) ===");
        // Narrowing conversions require explicit casting
        // double → float → long → int → short → byte
        // double → float → long → int → char

        double doubleValue = 10.5;
        float floatValue = (float) doubleValue;  // double to float
        long longValue = (long) floatValue;      // float to long
        int intValue = (int) longValue;          // long to int
        short shortValue = (short) intValue;     // int to short
        byte byteValue = (byte) shortValue;      // short to byte

        System.out.println("Double value: " + doubleValue);
        System.out.println("After narrowing to float: " + floatValue);
        System.out.println("After narrowing to long: " + longValue);
        System.out.println("After narrowing to int: " + intValue);
        System.out.println("After narrowing to short: " + shortValue);
        System.out.println("After narrowing to byte: " + byteValue);

        // int to char (narrowing)
        int intChar = 66;
        char charValue = (char) intChar;  // int to char
        System.out.println("Int 66 to char: " + charValue);

        // Compound assignment operators perform implicit casting
        byte b = 10;
        // b = b + 5;  // Compile error: b + 5 is promoted to int
        b += 5;        // This works because += includes an implicit cast
        System.out.println("Byte after compound assignment: " + b);
    }

    private static void demonstrateReferenceTypeCasting() {
        System.out.println("\n=== Reference Type Casting ===");

        // Upcasting (implicit) - casting to a supertype
        Dog dog = new Dog();
        Animal animal = dog;  // Upcast (implicit)
        System.out.println("Upcasting Dog to Animal: " + animal.getClass().getSimpleName());

        // Downcasting (explicit) - casting to a subtype
        Animal genericAnimal = new Dog();
        // Dog specificDog = genericAnimal;  // Compile error: explicit cast needed
        Dog specificDog = (Dog) genericAnimal;  // Downcast (explicit)
        System.out.println("Downcasting Animal to Dog: " + specificDog.getClass().getSimpleName());

        // instanceof operator to check before casting
        Animal anotherAnimal = new Cat();
        if (anotherAnimal instanceof Dog) {
            Dog anotherDog = (Dog) anotherAnimal;
            System.out.println("This won't execute because anotherAnimal is a Cat");
        } else {
            System.out.println("anotherAnimal is not a Dog, it's a " + anotherAnimal.getClass().getSimpleName());
        }

        // Pattern matching with instanceof (Java 16+)
        if (anotherAnimal instanceof Cat cat) {
            // cat is already cast and available here
            System.out.println("Pattern matching found a " + cat.getClass().getSimpleName());
        }
    }

    private static void demonstrateAutoboxingConversions() {
        System.out.println("\n=== Autoboxing and Unboxing Conversions ===");

        // Autoboxing: primitive to wrapper
        int primitiveInt = 42;
        Integer wrapperInt = primitiveInt;  // Autoboxing
        System.out.println("Autoboxing int to Integer: " + wrapperInt);

        // Unboxing: wrapper to primitive
        Double wrapperDouble = 3.14;
        double primitiveDouble = wrapperDouble;  // Unboxing
        System.out.println("Unboxing Double to double: " + primitiveDouble);

        // Autoboxing in method calls
        printNumber(100);  // Autoboxing int to Integer

        // Unboxing in arithmetic operations
        Integer a = 10;
        Integer b = 20;
        int sum = a + b;  // Unboxing, addition, then assignment
        System.out.println("Sum after unboxing: " + sum);
    }

    private static void printNumber(Integer num) {
        System.out.println("Received Integer: " + num);
    }

    private static void demonstrateStringConversions() {
        System.out.println("\n=== String Conversions ===");

        // Primitive to String
        int num = 42;
        String str1 = Integer.toString(num);
        String str2 = String.valueOf(num);
        String str3 = "" + num;  // Concatenation with empty string

        System.out.println("Integer.toString(): " + str1);
        System.out.println("String.valueOf(): " + str2);
        System.out.println("Concatenation: " + str3);

        // String to primitive
        String numStr = "123";
        int parsedInt = Integer.parseInt(numStr);
        double parsedDouble = Double.parseDouble("3.14");
        boolean parsedBool = Boolean.parseBoolean("true");

        System.out.println("Parsed int: " + parsedInt);
        System.out.println("Parsed double: " + parsedDouble);
        System.out.println("Parsed boolean: " + parsedBool);

        // String to wrapper
        Integer wrapperInt = Integer.valueOf(numStr);
        System.out.println("String to Integer wrapper: " + wrapperInt);

        // Handling parsing exceptions
        try {
            int invalidInt = Integer.parseInt("not a number");
        } catch (NumberFormatException e) {
            System.out.println("Caught exception: " + e.getClass().getSimpleName());
        }
    }

    private static void demonstrateGotchas() {
        System.out.println("\n=== Common Gotchas and Edge Cases ===");

        // GOTCHA 1: Loss of precision in narrowing conversions
        System.out.println("\nGOTCHA 1: Loss of precision");
        double largeDouble = 1234.5678;
        int truncatedInt = (int) largeDouble;
        System.out.println("Double " + largeDouble + " cast to int: " + truncatedInt + " (decimal part lost)");

        // GOTCHA 2: Overflow in narrowing conversions
        System.out.println("\nGOTCHA 2: Overflow in narrowing");
        int largeInt = 130;
        byte smallByte = (byte) largeInt;  // 130 is out of byte range (-128 to 127)
        System.out.println("Int " + largeInt + " cast to byte: " + smallByte + " (overflow occurred)");

        // GOTCHA 3: char and numeric conversions
        System.out.println("\nGOTCHA 3: char conversions");
        char ch = 'A';
        int chInt = ch;
        System.out.println("char 'A' to int: " + chInt);

        int negativeInt = -65;
        // char negativeChar = (char) negativeInt;  // This works but may be unexpected
        System.out.println("int -65 to char: " + (char) negativeInt);

        // GOTCHA 4: ClassCastException in reference casting
        System.out.println("\nGOTCHA 4: ClassCastException");
        Animal animal = new Cat();
        try {
            // This compiles but fails at runtime
            Dog impossibleDog = (Dog) animal;
        } catch (ClassCastException e) {
            System.out.println("Caught ClassCastException: Can't cast Cat to Dog");
        }

        // GOTCHA 5: Floating-point to integer conversion
        System.out.println("\nGOTCHA 5: Floating-point to integer");
        System.out.println("(int) Math.floor(3.99): " + (int) Math.floor(3.99));  // 3
        System.out.println("(int) 3.99: " + (int) 3.99);  // 3 (truncates, doesn't round)
        System.out.println("Math.round(3.99): " + Math.round(3.99));  // 4 (rounds)

        // GOTCHA 6: Widening followed by narrowing
        System.out.println("\nGOTCHA 6: Widening followed by narrowing");
        byte b1 = 50;
        byte b2 = 100;
        // byte sum = b1 + b2;  // Error: int cannot be converted to byte
        byte sum = (byte) (b1 + b2);  // Need explicit cast
        System.out.println("byte sum with cast: " + sum);

        // GOTCHA 7: Unexpected behavior with wrapper equality
        System.out.println("\nGOTCHA 7: Wrapper equality");
        Integer i1 = 127;
        Integer i2 = 127;
        System.out.println("Integer 127 == Integer 127: " + (i1 == i2));  // true (within cache)

        Integer i3 = 200;
        Integer i4 = 200;
        System.out.println("Integer 200 == Integer 200: " + (i3 == i4));  // false (outside cache)
        System.out.println("Integer 200 equals() Integer 200: " + i3.equals(i4));  // true

        // GOTCHA 8: Numeric promotion in expressions
        System.out.println("\nGOTCHA 8: Numeric promotion");
        byte byteVal = 10;
        short shortVal = 20;
        // short result = byteVal + shortVal;  // Error: promoted to int
        int result = byteVal + shortVal;  // Works fine
        System.out.println("byte + short (as int): " + result);
    }
}

// Classes for reference type casting demonstration
class Animal {}
class Dog extends Animal {}
class Cat extends Animal {}