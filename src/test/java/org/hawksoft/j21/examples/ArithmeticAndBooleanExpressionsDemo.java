package org.hawksoft.j21.examples;

/**
 * Demonstrates arithmetic and boolean expressions in Java.
 * This example covers operator precedence, arithmetic operations, and logical operations.
 */
public class ArithmeticAndBooleanExpressionsDemo {
    public static void main(String[] args) {
        // Arithmetic expressions and precedence
        demonstrateArithmeticExpressions();
        
        // Boolean expressions and logical operators
        demonstrateBooleanExpressions();
        
        // Bitwise operations
        demonstrateBitwiseOperations();
        
        // Compound assignment operators
        demonstrateCompoundAssignment();
        
        // Increment and decrement operators
        demonstrateIncrementDecrement();
    }
    
    private static void demonstrateArithmeticExpressions() {
        System.out.println("\n=== Arithmetic Expressions and Precedence ===");
        
        // Basic arithmetic operations
        int addition = 5 + 3;        // 8
        int subtraction = 5 - 3;     // 2
        int multiplication = 5 * 3;  // 15
        int division = 5 / 3;        // 1 (integer division)
        int modulus = 5 % 3;         // 2 (remainder)
        
        System.out.println("5 + 3 = " + addition);
        System.out.println("5 - 3 = " + subtraction);
        System.out.println("5 * 3 = " + multiplication);
        System.out.println("5 / 3 = " + division + " (integer division)");
        System.out.println("5 % 3 = " + modulus + " (remainder)");
        
        // Floating-point division
        double floatDivision = 5.0 / 3.0;  // 1.6666...
        System.out.println("5.0 / 3.0 = " + floatDivision + " (floating-point division)");
        
        // Operator precedence
        int result1 = 10 + 5 * 2;     // 20, not 30 (multiplication has higher precedence)
        int result2 = (10 + 5) * 2;   // 30 (parentheses override default precedence)
        int result3 = 10 + 5 * 2 - 8 / 4;  // 18 (10 + 10 - 2)
        
        System.out.println("\nOperator precedence examples:");
        System.out.println("10 + 5 * 2 = " + result1 + " (multiplication before addition)");
        System.out.println("(10 + 5) * 2 = " + result2 + " (parentheses override precedence)");
        System.out.println("10 + 5 * 2 - 8 / 4 = " + result3 + " (multiplication/division before addition/subtraction)");
        
        // Integer overflow
        int maxInt = Integer.MAX_VALUE;
        int overflowResult = maxInt + 1;
        
        System.out.println("\nInteger overflow:");
        System.out.println("Integer.MAX_VALUE = " + maxInt);
        System.out.println("Integer.MAX_VALUE + 1 = " + overflowResult + " (overflow to negative)");
        
        // Division by zero
        try {
            int divByZero = 5 / 0;
            System.out.println("This won't print due to exception");
        } catch (ArithmeticException e) {
            System.out.println("\nDivision by zero throws ArithmeticException");
        }
        
        // Floating-point division by zero
        double floatDivByZero = 5.0 / 0.0;
        System.out.println("5.0 / 0.0 = " + floatDivByZero + " (floating-point division by zero)");
    }
    
    private static void demonstrateBooleanExpressions() {
        System.out.println("\n=== Boolean Expressions and Logical Operators ===");
        
        // Comparison operators
        boolean equal = (5 == 5);          // true
        boolean notEqual = (5 != 3);       // true
        boolean greaterThan = (5 > 3);     // true
        boolean lessThan = (5 < 10);       // true
        boolean greaterOrEqual = (5 >= 5); // true
        boolean lessOrEqual = (5 <= 3);    // false
        
        System.out.println("5 == 5: " + equal);
        System.out.println("5 != 3: " + notEqual);
        System.out.println("5 > 3: " + greaterThan);
        System.out.println("5 < 10: " + lessThan);
        System.out.println("5 >= 5: " + greaterOrEqual);
        System.out.println("5 <= 3: " + lessOrEqual);
        
        // Logical operators
        boolean and = true && false;       // false (both must be true)
        boolean or = true || false;        // true (at least one must be true)
        boolean not = !true;               // false (negation)
        
        System.out.println("\nLogical operators:");
        System.out.println("true && false: " + and);
        System.out.println("true || false: " + or);
        System.out.println("!true: " + not);
        
        // Operator precedence
        boolean precedence1 = true && false || true;  // true (&& has higher precedence than ||)
        boolean precedence2 = true && (false || true); // true (same result due to precedence)
        boolean precedence3 = (true && false) || true; // true (explicit grouping, same result)
        
        System.out.println("\nLogical operator precedence:");
        System.out.println("true && false || true: " + precedence1 + " (&& before ||)");
        System.out.println("true && (false || true): " + precedence2);
        System.out.println("(true && false) || true: " + precedence3);
        
        // Short-circuit evaluation
        boolean shortCircuit1 = false && isTrue();  // false (second operand not evaluated)
        boolean shortCircuit2 = true || isTrue();   // true (second operand not evaluated)
        
        System.out.println("\nShort-circuit evaluation:");
        System.out.println("false && isTrue(): " + shortCircuit1 + " (isTrue() not called)");
        System.out.println("true || isTrue(): " + shortCircuit2 + " (isTrue() not called)");
        
        // Non-short-circuit operators
        boolean b1 = true;
        boolean b2 = false;
        boolean bitwiseAnd = b1 & b2;  // false (evaluates both sides)
        boolean bitwiseOr = b1 | b2;   // true (evaluates both sides)
        
        System.out.println("\nNon-short-circuit operators:");
        System.out.println("true & false: " + bitwiseAnd + " (evaluates both sides)");
        System.out.println("true | false: " + bitwiseOr + " (evaluates both sides)");
    }
    
    private static boolean isTrue() {
        System.out.println("isTrue() method was called");
        return true;
    }
    
    private static void demonstrateBitwiseOperations() {
        System.out.println("\n=== Bitwise Operations ===");
        
        int a = 5;  // 0101 in binary
        int b = 3;  // 0011 in binary
        
        int bitwiseAnd = a & b;       // 0001 = 1 (bitwise AND)
        int bitwiseOr = a | b;        // 0111 = 7 (bitwise OR)
        int bitwiseXor = a ^ b;       // 0110 = 6 (bitwise XOR)
        int bitwiseNot = ~a;          // 1010 = -6 (bitwise NOT, inverts all bits)
        
        System.out.println("Bitwise operations on 5 (0101) and 3 (0011):");
        System.out.println("5 & 3 = " + bitwiseAnd + " (0101 & 0011 = 0001)");
        System.out.println("5 | 3 = " + bitwiseOr + " (0101 | 0011 = 0111)");
        System.out.println("5 ^ 3 = " + bitwiseXor + " (0101 ^ 0011 = 0110)");
        System.out.println("~5 = " + bitwiseNot + " (complement of 0101)");
        
        // Shift operators
        int leftShift = a << 1;       // 1010 = 10 (shift left by 1)
        int rightShift = a >> 1;      // 0010 = 2 (shift right by 1)
        int unsignedRightShift = -5 >>> 1;  // shift right, fill with zeros
        int signedRightShift = -5 >> 1;  // shift right, fill with zeros

        System.out.println("\nShift operations:");
        System.out.println("5 << 1 = " + leftShift + " (0101 -> 1010)");
        System.out.println("5 >> 1 = " + rightShift + " (0101 -> 0010)");
        System.out.println("-5 >>> 1 = " + unsignedRightShift + " (unsigned right shift)");
        System.out.println("-5 >> 1 = " + signedRightShift + " (signed right shift)");

        var x = Integer.MIN_VALUE + 0x1fffffff;
        System.out.println(Integer.toBinaryString(x));
        for (int i = 0; i < 50; i++) {
            x >>= 1;
            System.out.println(Integer.toBinaryString(x));
        }
    }
    
    private static void demonstrateCompoundAssignment() {
        System.out.println("\n=== Compound Assignment Operators ===");
        
        int x = 10;
        
        x += 5;  // x = x + 5
        System.out.println("x += 5: " + x);  // 15
        
        x -= 3;  // x = x - 3
        System.out.println("x -= 3: " + x);  // 12
        
        x *= 2;  // x = x * 2
        System.out.println("x *= 2: " + x);  // 24
        
        x /= 4;  // x = x / 4
        System.out.println("x /= 4: " + x);  // 6
        
        x %= 4;  // x = x % 4
        System.out.println("x %= 4: " + x);  // 2
        
        // Bitwise compound operators
        x = 5;
        x &= 3;  // x = x & 3
        System.out.println("\n x = 5; x &= 3: " + x);  // 1
        
        x = 5;
        x |= 3;  // x = x | 3
        System.out.println(" x = 5; x |= 3: " + x);  // 7
        
        x = 5;
        x ^= 3;  // x = x ^ 3
        System.out.println(" x = 5; x ^= 3: " + x);  // 6
        
        x = 5;
        x <<= 1;  // x = x << 1
        System.out.println(" x = 5; x <<= 1: " + x);  // 10
        
        x = 5;
        x >>= 1;  // x = x >> 1
        System.out.println(" x = 5; x >>= 1: " + x);  // 2
    }
    
    private static void demonstrateIncrementDecrement() {
        System.out.println("\n=== Increment and Decrement Operators ===");
        
        int a = 5;
        int b = 5;
        
        // Prefix increment (++a): increment first, then use the value
        int resultA = ++a;
        
        // Postfix increment (b++): use the value first, then increment
        int resultB = b++;
        
        System.out.println("Original value: 5");
        System.out.println("After ++a: a = " + a + ", resultA = " + resultA);
        System.out.println("After b++: b = " + b + ", resultB = " + resultB);
        
        // More complex examples
        int i = 5;
        int j = 5;
        
        int resultI = ++i + ++i;  // Behavior can be confusing and implementation-dependent
        int resultJ = j++ + j++;  // Avoid this kind of code in practice
        
        System.out.println("\nComplex examples (avoid in practice):");
        System.out.println("++i + ++i with i starting at 5: i = " + i + ", result = " + resultI);
        System.out.println("j++ + j++ with j starting at 5: j = " + j + ", result = " + resultJ);
        
        // Practical usage in loops
        System.out.println("\nIncrement in loops:");
        for (int k = 0; k < 3; k++) {
            System.out.println("Loop iteration: " + k);
        }
    }
}