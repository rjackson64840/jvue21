package org.hawksoft.j21.examples;

import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates primitive types and their wrapper classes in Java.
 * This example covers basic types, autoboxing/unboxing, wrapper methods, and common gotchas.
 */
public class PrimitivesAndWrappersDemo {
    public static void main(String[] args) {
        // Basic primitive types and their wrapper classes
        demonstrateBasicTypes();

        // Auto-boxing and unboxing
        demonstrateAutoboxing();

        // Wrapper class methods and constants
        demonstrateWrapperMethods();

        // Common gotchas and edge cases
        demonstrateGotchas();
    }

    private static void demonstrateBasicTypes() {
        System.out.println("\n=== Basic Primitive Types and Wrapper Classes ===");

        // Integer types
        byte b = 127;                  // 8-bit, -128 to 127
        short s = 32767;               // 16-bit, -32,768 to 32,767
        int i = 2_147_483_647;         // 32-bit, -2^31 to 2^31-1
        long l = 9_223_372_036_854_775_807L; // 64-bit, -2^63 to 2^63-1, note the L suffix

        // Floating-point types
        float f = 3.14f;               // 32-bit, note the f suffix
        double d = 3.14159265359;      // 64-bit, default for decimal literals

        // Character type
        char c = 'A';                 // 16-bit Unicode character

        // Boolean type
        boolean bool = true;           // true or false

        // Corresponding wrapper classes
        Byte wrapperB = Byte.valueOf(b);
        Short wrapperS = Short.valueOf(s);
        Integer wrapperI = Integer.valueOf(i);
        Long wrapperL = Long.valueOf(l);
        Float wrapperF = Float.valueOf(f);
        Double wrapperD = Double.valueOf(d);
        Character wrapperC = Character.valueOf(c);
        Boolean wrapperBool = Boolean.valueOf(bool);

        // Display values
        System.out.println("byte: " + b + ", Byte: " + wrapperB);
        System.out.println("short: " + s + ", Short: " + wrapperS);
        System.out.println("int: " + i + ", Integer: " + wrapperI);
        System.out.println("long: " + l + ", Long: " + wrapperL);
        System.out.println("float: " + f + ", Float: " + wrapperF);
        System.out.println("double: " + d + ", Double: " + wrapperD);
        System.out.println("char: " + c + ", Character: " + wrapperC);
        System.out.println("boolean: " + bool + ", Boolean: " + wrapperBool);

        // Size in bits/bytes
        System.out.println("\nSize of primitive types:");
        System.out.println("byte: " + Byte.SIZE + " bits, " + Byte.BYTES + " bytes");
        System.out.println("short: " + Short.SIZE + " bits, " + Short.BYTES + " bytes");
        System.out.println("int: " + Integer.SIZE + " bits, " + Integer.BYTES + " bytes");
        System.out.println("long: " + Long.SIZE + " bits, " + Long.BYTES + " bytes");
        System.out.println("float: " + Float.SIZE + " bits, " + Float.BYTES + " bytes");
        System.out.println("double: " + Double.SIZE + " bits, " + Double.BYTES + " bytes");
        System.out.println("char: " + Character.SIZE + " bits, " + Character.BYTES + " bytes");
        // boolean size is JVM-dependent, typically 1 bit stored in 1 byte
    }

    private static void demonstrateAutoboxing() {
        System.out.println("\n=== Auto-boxing and Unboxing ===");

        // Auto-boxing: primitive -> wrapper
        int primitiveInt = 42;
        Integer wrapperInt = primitiveInt;  // Auto-boxing
        System.out.println("Auto-boxing: " + primitiveInt + " -> " + wrapperInt);

        // Unboxing: wrapper -> primitive
        Double wrapperDouble = 3.14;
        double primitiveDouble = wrapperDouble;  // Unboxing
        System.out.println("Unboxing: " + wrapperDouble + " -> " + primitiveDouble);

        // Auto-boxing in collections
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);    // Auto-boxing 1 to Integer
        numbers.add(2);    // Auto-boxing 2 to Integer
        numbers.add(3);    // Auto-boxing 3 to Integer
        System.out.println("List with auto-boxed values: " + numbers);

        // Unboxing in expressions
        int sum = numbers.get(0) + numbers.get(1);  // Unboxing Integer to int
        System.out.println("Sum (with unboxing): " + sum);

        // Auto-boxing and unboxing in method calls
        printNumber(42);  // Auto-boxing
        int result = getNumber();  // Unboxing
        System.out.println("Method result (unboxed): " + result);
    }

    private static void printNumber(Integer num) {
        System.out.println("Received number: " + num);
    }

    private static Integer getNumber() {
        return 100;  // Auto-boxing
    }

    private static void demonstrateWrapperMethods() {
        System.out.println("\n=== Wrapper Class Methods and Constants ===");

        // Min and max values
        System.out.println("Integer range: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("Long range: " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
        System.out.println("Double range: " + Double.MIN_VALUE + " to " + Double.MAX_VALUE);

        // Parsing methods
        String numStr = "123";
        int parsedInt = Integer.parseInt(numStr);
        double parsedDouble = Double.parseDouble("3.14");
        boolean parsedBool = Boolean.parseBoolean("true");

        System.out.println("Parsed int: " + parsedInt);
        System.out.println("Parsed double: " + parsedDouble);
        System.out.println("Parsed boolean: " + parsedBool);

        // Converting to different bases
        System.out.println("42 in binary: " + Integer.toBinaryString(42));
        System.out.println("42 in octal: " + Integer.toOctalString(42));
        System.out.println("42 in hex: " + Integer.toHexString(42));

        // Character methods
        System.out.println("Is 'A' a letter? " + Character.isLetter('A'));
        System.out.println("Is '9' a digit? " + Character.isDigit('9'));
        System.out.println("Uppercase 'a': " + Character.toUpperCase('a'));

        // Boolean constants
        System.out.println("Boolean.TRUE: " + Boolean.TRUE);
        System.out.println("Boolean.FALSE: " + Boolean.FALSE);
    }

    private static void demonstrateGotchas() {
        System.out.println("\n=== Common Gotchas and Edge Cases ===");

        // GOTCHA 1: NullPointerException with unboxing
        System.out.println("GOTCHA 1: NullPointerException with unboxing");

        Integer nullInteger = null;
        try {
            int willThrow = nullInteger; // Unboxing null causes NullPointerException
            System.out.println(willThrow); // This line never executes
        } catch (NullPointerException e) {
            System.out.println("NullPointerException caught: Attempted to unbox null");
        }

        // GOTCHA 2: Integer cache (-128 to 127)
        System.out.println("\nGOTCHA 2: Integer cache (-128 to 127)");

        Integer a = 100;
        Integer b = 100;
        System.out.println("a == b for 100: " + (a == b)); // true, both reference same cached object

        Integer c = 1000;
        Integer d = 1000;
        System.out.println("c == d for 1000: " + (c == d)); // false, outside cache range

        System.out.println("c.equals(d): " + c.equals(d)); // true, compares values

        // GOTCHA 3: Overflow and underflow
        System.out.println("\nGOTCHA 3: Overflow and underflow");

        int maxInt = Integer.MAX_VALUE;
        System.out.println("Max int: " + maxInt);
        System.out.println("Max int + 1: " + (maxInt + 1)); // Overflows to negative

        int minInt = Integer.MIN_VALUE;
        System.out.println("Min int: " + minInt);
        System.out.println("Min int - 1: " + (minInt - 1)); // Underflows to positive

        // GOTCHA 4: Floating-point precision
        System.out.println("\nGOTCHA 4: Floating-point precision");

        double result = 0.1 + 0.2;
        System.out.println("0.1 + 0.2 = " + result); // Not exactly 0.3 due to binary representation
        System.out.println("(0.1 + 0.2) == 0.3: " + (result == 0.3)); // false

        // GOTCHA 5: Character comparisons
        System.out.println("\nGOTCHA 5: Character comparisons");

        char char1 = 'A';
        int charInt = 65; // ASCII value of 'A'

        System.out.println("'A' == 65: " + (char1 == charInt)); // true
        System.out.println("(int)'A': " + (int)char1);

        // GOTCHA 6: Boolean wrapper peculiarities
        System.out.println("\nGOTCHA 6: Boolean wrapper peculiarities");

        Boolean bool1 = Boolean.valueOf("true");
        Boolean bool2 = Boolean.valueOf("TRUE"); // Case insensitive
        Boolean bool3 = Boolean.valueOf("TrUe"); // Case insensitive
        Boolean bool4 = Boolean.valueOf("yes");  // Anything other than "true" (case insensitive) is false

        System.out.println("Boolean.valueOf(\"true\"): " + bool1);
        System.out.println("Boolean.valueOf(\"TRUE\"): " + bool2);
        System.out.println("Boolean.valueOf(\"TrUe\"): " + bool3);
        System.out.println("Boolean.valueOf(\"yes\"): " + bool4);

        // GOTCHA 7: Widening vs. boxing
        System.out.println("\nGOTCHA 7: Widening vs. boxing");

        // Widening takes precedence over boxing
        printDouble(10); // int widened to double, not boxed to Integer

        // This would be ambiguous and won't compile:
        // printObject(10); // Error: reference to printObject is ambiguous

        // GOTCHA 8: Type compatibility in math operations
        System.out.println("\nGOTCHA 8: Type compatibility in math operations");

        // Implicit widening in mixed-type operations
        byte byteVal = 10;
        short shortVal = 20;
        int intVal = 30;
        long longVal = 40L;
        float floatVal = 50.5f;
        double doubleVal = 60.6;

        // The result type is the widest type in the expression
        System.out.println("byte + short = int: " + (byteVal + shortVal)); // Result is int
        System.out.println("int + long = long: " + (intVal + longVal)); // Result is long
        System.out.println("long + float = float: " + (longVal + floatVal)); // Result is float
        System.out.println("float + double = double: " + (floatVal + doubleVal)); // Result is double

        // Compound assignment operators perform implicit casting
        byte b1 = 10;
        b1 += 5; // This works, equivalent to b1 = (byte)(b1 + 5)
        System.out.println("byte += int works: " + b1);

        // But direct assignment would not compile without explicit cast
        byte b2 = 10;
        // b2 = b2 + 5; // Compile error: possible loss of precision
        b2 = (byte)(b2 + 5); // This works with explicit cast
        System.out.println("byte = byte + int requires cast: " + b2);

        // Division gotchas
        System.out.println("Integer division: 5/2 = " + (5/2)); // Result is 2, not 2.5
        System.out.println("Float division: 5f/2 = " + (5f/2)); // Result is 2.5

        // Integer division by zero throws ArithmeticException
        try {
            int divByZero = 5 / 0;
            System.out.println(divByZero); // This line never executes
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught: Integer division by zero");
        }

        // But floating-point division by zero gives special values
        System.out.println("5.0/0.0 = " + (5.0/0.0)); // Positive infinity
        System.out.println("0.0/0.0 = " + (0.0/0.0)); // NaN (Not a Number)
        System.out.println("Is NaN equal to itself? " + (Double.NaN == Double.NaN)); // false!
        System.out.println("Proper way to check for NaN: " + Double.isNaN(0.0/0.0)); // true

        char ch = 'a';
        double dbl = ch;
        System.out.println("ch = " + ch + ", dbl = " + dbl);
        System.out.println("ch == dbl? " + (dbl == ch));
        System.out.println("dbl + ch = " + (dbl + ch));
    }

    private static void printDouble(double d) {
        System.out.println("Called printDouble(double): " + d);
    }

    private static void printObject(Integer i) {
        System.out.println("Called printObject(Integer): " + i);
    }

    private static void printObject(Long l) {
        System.out.println("Called printObject(Long): " + l);
    }
}
