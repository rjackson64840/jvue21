package org.hawksoft.j21.examples;

/**
 * Demonstrates switch statements and expressions in Java.
 * This example covers traditional switch statements, switch expressions,
 * multiple case labels, switch with strings and enums, yield, and common gotchas.
 */
public class SwitchDemo {
    public static void main(String[] args) {
        // Traditional switch statements
        demonstrateTraditionalSwitch();

        // Switch expressions (Java 14+)
        demonstrateSwitchExpressions();

        // Multiple case labels
        demonstrateMultipleCaseLabels();

        // Switch with strings
        demonstrateSwitchWithStrings();

        // Switch with enums
        demonstrateSwitchWithEnums();

        // Yield in switch expressions
        demonstrateYieldInSwitch();

        // Common gotchas and edge cases
        demonstrateGotchas();
    }

    private static void demonstrateTraditionalSwitch() {
        System.out.println("\n=== Traditional Switch Statement ===");

        int day = 3;

        // Basic switch statement
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day");
                break;
        }

        // Switch without breaks (fall-through behavior)
        int month = 8;
        String season;

        switch (month) {
            case 12:
            case 1:
            case 2:
                season = "Winter";
                break;
            case 3:
            case 4:
            case 5:
                season = "Spring";
                break;
            case 6:
            case 7:
            case 8:
                season = "Summer";
                break;
            case 9:
            case 10:
            case 11:
                season = "Fall";
                break;
            default:
                season = "Invalid month";
                break;
        }

        System.out.println("Season for month " + month + ": " + season);
    }

    private static void demonstrateSwitchExpressions() {
        System.out.println("\n=== Switch Expressions (Java 14+) ===");

        int day = 3;

        // Switch expression with arrow syntax
        String dayName = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Invalid day";
        };

        System.out.println("Day " + day + " is " + dayName);

        // Switch expression with traditional case syntax
        String dayType = switch (day) {
            case 1, 2, 3, 4, 5: {
                System.out.println("Calculating day type...");
                yield "Weekday";
            }
            case 6, 7: {
                System.out.println("Calculating day type...");
                yield "Weekend";
            }
            default: {
                System.out.println("Invalid day provided");
                yield "Unknown";
            }
        };

        System.out.println("Day " + day + " is a " + dayType);
    }

    private static void demonstrateMultipleCaseLabels() {
        System.out.println("\n=== Multiple Case Labels ===");

        char grade = 'B';

        // Traditional switch with multiple cases
        switch (grade) {
            case 'A':
                System.out.println("Excellent!");
                break;
            case 'B':
            case 'C':
                System.out.println("Well done");
                break;
            case 'D':
                System.out.println("You passed");
                break;
            case 'F':
                System.out.println("Try again");
                break;
            default:
                System.out.println("Invalid grade");
                break;
        }

        // Switch expression with comma-separated case labels
        String feedback = switch (grade) {
            case 'A' -> "Excellent!";
            case 'B', 'C' -> "Well done";
            case 'D' -> "You passed";
            case 'F' -> "Try again";
            default -> "Invalid grade";
        };

        System.out.println("Feedback for grade " + grade + ": " + feedback);
    }

    private static void demonstrateSwitchWithStrings() {
        System.out.println("\n=== Switch with Strings (Java 7+) ===");

        String day = "Wednesday";

        // Switch with string values
        switch (day) {
            case "Monday":
                System.out.println("Start of work week");
                break;
            case "Wednesday":
                System.out.println("Midweek");
                break;
            case "Friday":
                System.out.println("End of work week");
                break;
            case "Saturday":
            case "Sunday":
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Regular day");
                break;
        }

        // Switch expression with strings
        int dayNumber = switch (day.toLowerCase()) {
            case "monday" -> 1;
            case "tuesday" -> 2;
            case "wednesday" -> 3;
            case "thursday" -> 4;
            case "friday" -> 5;
            case "saturday" -> 6;
            case "sunday" -> 7;
            default -> -1;
        };

        System.out.println(day + " is day number " + dayNumber);
    }

    // Enum for demonstration
    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    private static void demonstrateSwitchWithEnums() {
        System.out.println("\n=== Switch with Enums ===");

        Day today = Day.WEDNESDAY;

        // Switch with enum values
        switch (today) {
            case MONDAY:
                System.out.println("Start of work week");
                break;
            case WEDNESDAY:
                System.out.println("Midweek");
                break;
            case FRIDAY:
                System.out.println("End of work week");
                break;
            case SATURDAY:
            case SUNDAY:
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Regular day");
                break;
        }

        // Switch expression with enums
        boolean isWeekend = switch (today) {
            case SATURDAY, SUNDAY -> true;
            default -> false;
        };

        System.out.println("Is " + today + " a weekend? " + isWeekend);
    }

    private static void demonstrateYieldInSwitch() {
        System.out.println("\n=== Yield in Switch Expressions ===");

        int score = 85;

        // Using yield to return values from switch blocks
        char grade = switch (score / 10) {
            case 10:
            case 9: {
                System.out.println("Excellent score!");
                yield 'A';
            }
            case 8: {
                System.out.println("Good score!");
                yield 'B';
            }
            case 7: {
                System.out.println("Average score.");
                yield 'C';
            }
            case 6: {
                System.out.println("Below average score.");
                yield 'D';
            }
            default: {
                System.out.println("Failed.");
                yield 'F';
            }
        };

        System.out.println("Score " + score + " gets grade " + grade);

        // Yield with complex logic
        String message = switch (score) {
            case 100 -> "Perfect score!";
            default -> {
                String result;
                if (score >= 90) {
                    result = "Excellent";
                } else if (score >= 80) {
                    result = "Good";
                } else if (score >= 70) {
                    result = "Satisfactory";
                } else if (score >= 60) {
                    result = "Needs improvement";
                } else {
                    result = "Failed";
                }
                yield "Result: " + result;
            }
        };

        System.out.println(message);
    }

    private static void demonstrateGotchas() {
        System.out.println("\n=== Common Gotchas and Edge Cases ===");

        // GOTCHA 1: Missing break statements (fall-through)
        System.out.println("GOTCHA 1: Missing break statements");

        int value = 2;

        System.out.print("Without break (fall-through): ");
        switch (value) {
            case 1:
                System.out.print("One ");
            case 2:
                System.out.print("Two ");
            case 3:
                System.out.print("Three ");
            default:
                System.out.println("Done");
        }

        System.out.print("With break: ");
        switch (value) {
            case 1:
                System.out.print("One ");
                break;
            case 2:
                System.out.print("Two ");
                break;
            case 3:
                System.out.print("Three ");
                break;
            default:
                System.out.println("Done");
                break;
        }

        // GOTCHA 2: Null in switch with String
        System.out.println("\nGOTCHA 2: Null in switch with String");

        String str = null;

        try {
            switch (str) {
                case "null":
                    System.out.println("String is 'null'");
                    break;
                default:
                    System.out.println("Default case");
                    break;
            }
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        }

        // GOTCHA 3: Duplicate case labels
        System.out.println("\nGOTCHA 3: Duplicate case labels");

        int num = 1;

        // This would cause a compile error
        /*
        switch (num) {
            case 1:
                System.out.println("First case 1");
                break;
            case 1:  // Compile error: duplicate case label
                System.out.println("Second case 1");
                break;
            default:
                System.out.println("Default");
                break;
        }
        */

        // GOTCHA 4: Switch expression must cover all possible values
        System.out.println("\nGOTCHA 4: Exhaustiveness in switch expressions");

        Day someDay = Day.MONDAY;

        // This works because all enum values are covered or there's a default
        String result = switch (someDay) {
            case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY -> "Weekday";
            case SATURDAY, SUNDAY -> "Weekend";
            // If we remove any case without adding a default, it would be a compile error
        };

        System.out.println(someDay + " is a " + result);

        // GOTCHA 5: Constants only in case labels
        System.out.println("\nGOTCHA 5: Constants only in case labels");

        final int CONST_VALUE = 5;
        int regularValue = 5;

        switch (value) {
            case 1 + 1:  // OK: compile-time constant expression
                System.out.println("Two");
                break;
            case CONST_VALUE:  // OK: final constant
                System.out.println("Five");
                break;
            // case regularValue:  // Compile error: not a constant
            //    System.out.println("Not allowed");
            //    break;
            default:
                System.out.println("Other value");
                break;
        }
    }
}