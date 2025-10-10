// Topic B: Formatting messages

package org.hawksoft.j21.examples;

import java.util.*;
import java.text.*;

public class MessageFormattingDemo {
    public static void main(String[] args) {
        // Basic message formatting
        demonstrateBasicFormatting();

        // Number formatting in messages
        demonstrateNumberFormatting();

        // Date formatting in messages
        demonstrateDateFormatting();

        // Choice formatting
        demonstrateChoiceFormatting();

        // Complex message patterns
        demonstrateComplexPatterns();

        // ResourceBundle with MessageFormat
        demonstrateResourceBundleWithMessageFormat();
    }

    // Demonstrate basic message formatting
    private static void demonstrateBasicFormatting() {
        System.out.println("\nBasic Message Formatting:");

        // Simple message with placeholders
        String pattern = "Hello, {0}! Welcome to {1}.";
        MessageFormat formatter = new MessageFormat(pattern);

        // Format with arguments
        Object[] args1 = {"John", "Java"};
        String result1 = formatter.format(args1);
        System.out.println(result1);

        // Reuse formatter with different arguments
        Object[] args2 = {"Alice", "MessageFormat"};
        String result2 = formatter.format(args2);
        System.out.println(result2);

        // Static convenience method
        String result3 = MessageFormat.format(pattern, "Bob", "Programming");
        System.out.println(result3);

        // Escaping braces
        String patternWithBraces = "Use ''{0}'' to represent a placeholder.";
        String resultWithBraces = MessageFormat.format(patternWithBraces, "curly braces");
        System.out.println(resultWithBraces);

        // Argument reordering
        String reorderPattern = "{1} comes before {0} in this pattern.";
        String reordered = MessageFormat.format(reorderPattern, "second", "first");
        System.out.println(reordered);

        // Argument reuse
        String reusePattern = "{0} is repeated: {0}, and {0} again.";
        String reused = MessageFormat.format(reusePattern, "this argument");
        System.out.println(reused);
    }

    // Demonstrate number formatting in messages
    private static void demonstrateNumberFormatting() {
        System.out.println("\nNumber Formatting in Messages:");

        // Format numbers with different styles
        String pattern = "Results: {0,number,integer}, {1,number,currency}, {2,number,percent}";

        Object[] args = {1234.56, 1234.56, 0.75};
        String result = MessageFormat.format(pattern, args);
        System.out.println(result);

        // Custom number formats
        String customPattern = "Custom formats: {0,number,#,##0.00}, {1,number,000000.000}";
        Object[] customArgs = {1234.56, 78.9};
        String customResult = MessageFormat.format(customPattern, customArgs);
        System.out.println(customResult);

        // Locale-specific formatting
        MessageFormat frenchFormatter = new MessageFormat(pattern, Locale.FRANCE);
        String frenchResult = frenchFormatter.format(args);
        System.out.println("French locale: " + frenchResult);

        // Minimum integer digits
        String minIntPattern = "Min integer digits: {0,number,000.0}";
        Object[] minIntArgs = {42.5};
        String minIntResult = MessageFormat.format(minIntPattern, minIntArgs);
        System.out.println(minIntResult);

        // Minimum and maximum fraction digits
        String fractionPattern = "Fraction digits: {0,number,#.00##}";
        Object[] fractionArgs = {123.4567};
        String fractionResult = MessageFormat.format(fractionPattern, fractionArgs);
        System.out.println(fractionResult);

        // Grouping separator
        String groupingPattern = "With grouping: {0,number,#,###.##}";
        Object[] groupingArgs = {1234567.89};
        String groupingResult = MessageFormat.format(groupingPattern, groupingArgs);
        System.out.println(groupingResult);
    }

    // Demonstrate date formatting in messages
    private static void demonstrateDateFormatting() {
        System.out.println("\nDate Formatting in Messages:");

        // Get current date and time
        Date now = new Date();

        // Format date with different styles
        String pattern = "Date styles: {0,date,short}, {0,date,medium}, {0,date,long}, {0,date,full}";
        String result = MessageFormat.format(pattern, now);
        System.out.println(result);

        // Format time with different styles
        String timePattern = "Time styles: {0,time,short}, {0,time,medium}, {0,time,long}, {0,time,full}";
        String timeResult = MessageFormat.format(timePattern, now);
        System.out.println(timeResult);

        // Combined date and time
        String combinedPattern = "Date and time: {0,date} {0,time}";
        String combinedResult = MessageFormat.format(combinedPattern, now);
        System.out.println(combinedResult);

        // Custom date format
        String customPattern = "Custom date: {0,date,yyyy-MM-dd}";
        String customResult = MessageFormat.format(customPattern, now);
        System.out.println(customResult);

        // Locale-specific date formatting
        MessageFormat frenchFormatter = new MessageFormat(pattern, Locale.FRANCE);
        String frenchResult = frenchFormatter.format(new Object[]{now});
        System.out.println("French locale: " + frenchResult);

        // Multiple dates in one message
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, -7); // One week ago
        Date oneWeekAgo = calendar.getTime();

        String multiPattern = "Period: from {0,date} to {1,date}";
        Object[] multiArgs = {oneWeekAgo, now};
        String multiResult = MessageFormat.format(multiPattern, multiArgs);
        System.out.println(multiResult);
    }

    // Demonstrate choice formatting
    private static void demonstrateChoiceFormatting() {
        System.out.println("\nChoice Formatting:");

        // Simple choice format
        String pattern = "There {0,choice,0#are no files|1#is one file|1<are {0} files}.";

        for (int i = 0; i <= 3; i++) {
            String result = MessageFormat.format(pattern, i);
            System.out.println(result);
        }

        // Choice format with number formatting
        String pricePattern = "{0} costs {1,choice,0#nothing|0<${1,number,#.00}}.";

        Object[] args1 = {"Book", 0};
        Object[] args2 = {"Book", 25.99};

        System.out.println(MessageFormat.format(pricePattern, args1));
        System.out.println(MessageFormat.format(pricePattern, args2));

        // Nested choice formats
        String nestedPattern = "{0} {1,choice,0#has no tasks|1#has {2,choice,0#an easy task|1#a hard task}|1<has {1} tasks}.";

        Object[] nestedArgs1 = {"John", 0};
        Object[] nestedArgs2 = {"Alice", 1, 0};
        Object[] nestedArgs3 = {"Alice", 1, 1};
        Object[] nestedArgs4 = {"Bob", 5};

        System.out.println(MessageFormat.format(nestedPattern, nestedArgs1));
        System.out.println(MessageFormat.format(nestedPattern, nestedArgs2));
        System.out.println(MessageFormat.format(nestedPattern, nestedArgs3));
        System.out.println(MessageFormat.format(nestedPattern, nestedArgs4));

        // Using ChoiceFormat directly
        double[] limits = {0, 1, 2};
        String[] formats = {"no files", "one file", "{0} files"};
        ChoiceFormat choiceFormat = new ChoiceFormat(limits, formats);

        for (int i = 0; i <= 3; i++) {
            String result = choiceFormat.format(i);
            if (result.contains("{0}")) {
                result = result.replace("{0}", String.valueOf(i));
            }
            System.out.println("There are " + result + ".");
        }
    }

    // Demonstrate complex message patterns
    private static void demonstrateComplexPatterns() {
        System.out.println("\nComplex Message Patterns:");

        // Combining different format types
        String pattern = "On {0,date,long}, {1} paid {2,number,currency} for {3,choice,0#nothing|1#one item|1<{3} items}.";

        Object[] args = {new Date(), "John", 125.99, 3};
        String result = MessageFormat.format(pattern, args);
        System.out.println(result);

        // Using apostrophes (single quotes)
        String quotePattern = "Don''t forget to use ''single quotes'' for {0}.";
        String quoteResult = MessageFormat.format(quotePattern, "apostrophes");
        System.out.println(quoteResult);

        // Handling plurals with choice format
        String pluralPattern = "{0,choice,0#No apples|1#One apple|1<{0} apples} {0,choice,0#are|1#is|1<are} on the {1}.";

        for (int i = 0; i <= 3; i++) {
            String pluralResult = MessageFormat.format(pluralPattern, i, "table");
            System.out.println(pluralResult);
        }

        // Nested message formats
        String nestedPattern = "Report: {0} and {1,choice,0#none|1#{1,number,integer} item|1<{1,number,integer} items} for {2,date,short}.";

        Object[] nestedArgs = {"Summary", 5, new Date()};
        String nestedResult = MessageFormat.format(nestedPattern, nestedArgs);
        System.out.println(nestedResult);
    }

    // Demonstrate ResourceBundle with MessageFormat
    private static void demonstrateResourceBundleWithMessageFormat() {
        System.out.println("\nResourceBundle with MessageFormat:");

        // Create a ResourceBundle with message patterns
        ResourceBundle bundle = new ListResourceBundle() {
            @Override
            protected Object[][] getContents() {
                return new Object[][] {
                    {"greeting", "Hello, {0}!"},
                    {"farewell", "Goodbye, {0}. See you on {1,date,long}."},
                    {"items", "You have {0,choice,0#no items|1#one item|1<{0} items}."},
                    {"invoice", "Invoice #{0} for {1}: {2,number,currency}"}
                };
            }
        };

        // Format messages from the bundle
        String greeting = bundle.getString("greeting");
        String formattedGreeting = MessageFormat.format(greeting, "John");
        System.out.println(formattedGreeting);

        String farewell = bundle.getString("farewell");
        Calendar nextMeeting = Calendar.getInstance();
        nextMeeting.add(Calendar.WEEK_OF_YEAR, 1);
        String formattedFarewell = MessageFormat.format(farewell, "Alice", nextMeeting.getTime());
        System.out.println(formattedFarewell);

        String items = bundle.getString("items");
        for (int i = 0; i <= 2; i++) {
            String formattedItems = MessageFormat.format(items, i);
            System.out.println(formattedItems);
        }

        String invoice = bundle.getString("invoice");
        String formattedInvoice = MessageFormat.format(invoice, "12345", "Services", 1299.99);
        System.out.println(formattedInvoice);

        // Using a MessageFormat with a ResourceBundle pattern
        MessageFormat invoiceFormatter = new MessageFormat(bundle.getString("invoice"));
        Object[] invoiceArgs = {"98765", "Products", 499.95};
        String formattedInvoice2 = invoiceFormatter.format(invoiceArgs);
        System.out.println(formattedInvoice2);

        // Change the locale of the formatter
        invoiceFormatter.setLocale(Locale.FRANCE);
        String formattedInvoice3 = invoiceFormatter.format(invoiceArgs);
        System.out.println("French locale: " + formattedInvoice3);
    }
}