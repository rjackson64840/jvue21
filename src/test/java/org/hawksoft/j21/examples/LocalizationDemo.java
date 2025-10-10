// Topic A: Locales and resource bundles

package org.hawksoft.j21.examples;

import java.util.*;
import java.text.*;
import java.io.*;

public class LocalizationDemo {
    public static void main(String[] args) {
        // Working with Locales
        demonstrateLocales();

        // Resource bundles
        demonstrateResourceBundles();

        // Property resource bundles
        demonstratePropertyResourceBundles();

        // List resource bundles
        demonstrateListResourceBundles();

        // Resource bundle inheritance
        demonstrateResourceBundleInheritance();

        // Resource bundle fallback
        demonstrateResourceBundleFallback();
    }

    // Demonstrate working with Locales
    private static void demonstrateLocales() {
        System.out.println("\nWorking with Locales:");

        // Get the default locale
        Locale defaultLocale = Locale.getDefault();
        System.out.println("Default locale: " + defaultLocale);

        // Create locales
        Locale us = new Locale("en", "US");
        Locale uk = new Locale("en", "GB");
        Locale france = new Locale("fr", "FR");
        Locale canada = new Locale("fr", "CA");
        Locale japan = new Locale("ja", "JP");

        // Using predefined locales
        Locale usConstant = Locale.US;
        Locale ukConstant = Locale.UK;
        Locale franceConstant = Locale.FRANCE;
        Locale japanConstant = Locale.JAPAN;

        System.out.println("US locale: " + us + " (equals constant: " + us.equals(usConstant) + ")");
        System.out.println("UK locale: " + uk + " (equals constant: " + uk.equals(ukConstant) + ")");
        System.out.println("France locale: " + france + " (equals constant: " + france.equals(franceConstant) + ")");
        System.out.println("Canada (French) locale: " + canada);
        System.out.println("Japan locale: " + japan + " (equals constant: " + japan.equals(japanConstant) + ")");

        // Locale with variant
        Locale norwegianNynorsk = new Locale("no", "NO", "NY");
        System.out.println("Norwegian (Nynorsk) locale: " + norwegianNynorsk);

        // Using Locale.Builder (Java 7+)
        Locale chineseHongKong = new Locale.Builder()
            .setLanguage("zh")
            .setRegion("HK")
            .setScript("Hant")
            .build();
        System.out.println("Chinese (Hong Kong) locale: " + chineseHongKong);

        // Locale information
        System.out.println("\nLocale information for " + france + ":");
        System.out.println("Language: " + france.getLanguage() + " (" + france.getDisplayLanguage() + ")");
        System.out.println("Country: " + france.getCountry() + " (" + france.getDisplayCountry() + ")");
        System.out.println("Variant: " + france.getVariant());
        System.out.println("Display name: " + france.getDisplayName());

        // Display names in different locales
        System.out.println("\nDisplay names for " + japan + ":");
        System.out.println("In English: " + japan.getDisplayName(Locale.US));
        System.out.println("In French: " + japan.getDisplayName(Locale.FRANCE));
        System.out.println("In Japanese: " + japan.getDisplayName(Locale.JAPAN));

        // Available locales
        System.out.println("\nAvailable locales:");
        Locale[] availableLocales = Locale.getAvailableLocales();
        System.out.println("Number of available locales: " + availableLocales.length);

        // Print first 5 available locales
        for (int i = 0; i < 5 && i < availableLocales.length; i++) {
            Locale locale = availableLocales[i];
            System.out.println(locale + ": " + locale.getDisplayName());
        }

        // Setting the default locale
        System.out.println("\nChanging default locale:");
        System.out.println("Original default: " + Locale.getDefault());

        // Temporarily change default locale
        Locale originalDefault = Locale.getDefault();
        Locale.setDefault(Locale.FRANCE);
        System.out.println("New default: " + Locale.getDefault());

        // Restore original default
        Locale.setDefault(originalDefault);
        System.out.println("Restored default: " + Locale.getDefault());
    }

    // Demonstrate resource bundles
    private static void demonstrateResourceBundles() {
        System.out.println("\nResource Bundles:");

        // Note: In a real application, these resource bundles would be in separate files
        // For this example, we'll use property resource bundles created programmatically

        // Create a simple ResourceBundle
        ResourceBundle bundle = ResourceBundle.getBundle("messages", Locale.US);

        // This would normally load messages_en_US.properties, but for this example
        // we'll simulate it with a PropertyResourceBundle

        System.out.println("Resource bundle for " + Locale.US + ":");
        System.out.println("greeting: " + bundle.getString("greeting"));
        System.out.println("farewell: " + bundle.getString("farewell"));

        // Get a bundle for a different locale
        bundle = ResourceBundle.getBundle("messages", Locale.FRANCE);

        System.out.println("\nResource bundle for " + Locale.FRANCE + ":");
        System.out.println("greeting: " + bundle.getString("greeting"));
        System.out.println("farewell: " + bundle.getString("farewell"));

        // Get all keys in a bundle
        System.out.println("\nAll keys in the bundle:");
        Enumeration<String> keys = bundle.getKeys();
        while (keys.hasMoreElements()) {
            String key = keys.nextElement();
            System.out.println(key + ": " + bundle.getString(key));
        }

        // Check if a key exists
        String key = "greeting";
        boolean containsKey = bundle.containsKey(key);
        System.out.println("\nBundle contains key '" + key + "': " + containsKey);

        // Handle missing keys
        try {
            String value = bundle.getString("nonexistent");
            System.out.println("Value: " + value);
        } catch (MissingResourceException e) {
            System.out.println("Missing resource: " + e.getMessage());
        }
    }

    // Demonstrate property resource bundles
    private static void demonstratePropertyResourceBundles() {
        System.out.println("\nProperty Resource Bundles:");

        // Create property resource bundles programmatically
        // In a real application, these would be loaded from .properties files

        // Create US English properties
        Properties usProps = new Properties();
        usProps.setProperty("greeting", "Hello");
        usProps.setProperty("farewell", "Goodbye");
        usProps.setProperty("inquiry", "How are you?");

        // Create French properties
        Properties frProps = new Properties();
        frProps.setProperty("greeting", "Bonjour");
        frProps.setProperty("farewell", "Au revoir");
        frProps.setProperty("inquiry", "Comment allez-vous?");

        try {
            // Create PropertyResourceBundles
            ResourceBundle usBundle = new PropertyResourceBundle(
                new ByteArrayInputStream(propertiesToBytes(usProps)));
            ResourceBundle frBundle = new PropertyResourceBundle(
                new ByteArrayInputStream(propertiesToBytes(frProps)));

            // Use the bundles
            System.out.println("US English bundle:");
            System.out.println("greeting: " + usBundle.getString("greeting"));
            System.out.println("farewell: " + usBundle.getString("farewell"));
            System.out.println("inquiry: " + usBundle.getString("inquiry"));

            System.out.println("\nFrench bundle:");
            System.out.println("greeting: " + frBundle.getString("greeting"));
            System.out.println("farewell: " + frBundle.getString("farewell"));
            System.out.println("inquiry: " + frBundle.getString("inquiry"));

        } catch (IOException e) {
            System.out.println("Error creating PropertyResourceBundle: " + e.getMessage());
        }

        // In a real application, you would load properties files like this:
        /*
        try {
            // Load from a file
            FileInputStream fis = new FileInputStream("messages_en_US.properties");
            ResourceBundle bundle = new PropertyResourceBundle(fis);
            fis.close();

            // Or use ResourceBundle.getBundle which automatically finds and loads
            // the appropriate .properties file
            ResourceBundle bundle2 = ResourceBundle.getBundle("messages", Locale.US);
        } catch (IOException e) {
            e.printStackTrace();
        }
        */
    }

    // Helper method to convert Properties to byte array
    private static byte[] propertiesToBytes(Properties props) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        props.store(baos, null);
        return baos.toByteArray();
    }

    // Demonstrate list resource bundles
    private static void demonstrateListResourceBundles() {
        System.out.println("\nList Resource Bundles:");

        // In a real application, these would be defined as separate classes
        // For this example, we'll use anonymous inner classes

        // Create a ListResourceBundle for US English
        ResourceBundle usBundle = new ListResourceBundle() {
            @Override
            protected Object[][] getContents() {
                return new Object[][] {
                    {"greeting", "Hello"},
                    {"farewell", "Goodbye"},
                    {"count", Integer.valueOf(5)},
                    {"colors", new String[] {"red", "white", "blue"}}
                };
            }
        };

        // Create a ListResourceBundle for French
        ResourceBundle frBundle = new ListResourceBundle() {
            @Override
            protected Object[][] getContents() {
                return new Object[][] {
                    {"greeting", "Bonjour"},
                    {"farewell", "Au revoir"},
                    {"count", Integer.valueOf(5)},
                    {"colors", new String[] {"bleu", "blanc", "rouge"}}
                };
            }
        };

        // Use the US bundle
        System.out.println("US English ListResourceBundle:");
        System.out.println("greeting: " + usBundle.getString("greeting"));
        System.out.println("farewell: " + usBundle.getString("farewell"));
        System.out.println("count: " + usBundle.getObject("count"));

        // Get an array from the bundle
        String[] usColors = (String[]) usBundle.getObject("colors");
        System.out.print("colors: ");
        for (String color : usColors) {
            System.out.print(color + " ");
        }
        System.out.println();

        // Use the French bundle
        System.out.println("\nFrench ListResourceBundle:");
        System.out.println("greeting: " + frBundle.getString("greeting"));
        System.out.println("farewell: " + frBundle.getString("farewell"));

        // Get an array from the bundle
        String[] frColors = (String[]) frBundle.getObject("colors");
        System.out.print("colors: ");
        for (String color : frColors) {
            System.out.print(color + " ");
        }
        System.out.println();

        // Advantages of ListResourceBundle over PropertyResourceBundle
        System.out.println("\nAdvantages of ListResourceBundle:");
        System.out.println("1. Can store non-string objects");
        System.out.println("2. Can store arrays and collections");
        System.out.println("3. Type-safe at compile time");
        System.out.println("4. Better performance (no parsing required)");
    }

    // Demonstrate resource bundle inheritance
    private static void demonstrateResourceBundleInheritance() {
        System.out.println("\nResource Bundle Inheritance:");

        // Create parent bundle
        ResourceBundle parentBundle = new ListResourceBundle() {
            @Override
            protected Object[][] getContents() {
                return new Object[][] {
                    {"greeting", "Hello"},
                    {"farewell", "Goodbye"},
                    {"parent_only", "Parent bundle value"}
                };
            }
        };

        // Create child bundle that extends the parent
        ResourceBundle childBundle = new ListResourceBundle() {
            @Override
            protected Object[][] getContents() {
                return new Object[][] {
                    {"greeting", "Hi there"}, // Override parent value
                    {"child_only", "Child bundle value"}
                };
            }

            // In a real class, you would specify the parent bundle name
            // by overriding getParent() or through the class hierarchy
        };

        // Manually set parent-child relationship for this example
        // In a real application, this would be handled by ResourceBundle.getBundle()
        try {
            java.lang.reflect.Field parentField = ResourceBundle.class.getDeclaredField("parent");
            parentField.setAccessible(true);
            parentField.set(childBundle, parentBundle);
        } catch (Exception e) {
            System.out.println("Error setting parent bundle: " + e.getMessage());
            return;
        }

        // Use the child bundle
        System.out.println("Child bundle with inheritance:");
        System.out.println("greeting: " + childBundle.getString("greeting") + " (overridden)");
        System.out.println("farewell: " + childBundle.getString("farewell") + " (inherited)");
        System.out.println("parent_only: " + childBundle.getString("parent_only") + " (inherited)");
        System.out.println("child_only: " + childBundle.getString("child_only"));

        // In a real application, inheritance is based on locale specificity
        System.out.println("\nReal-world inheritance example:");
        System.out.println("messages_en_US.properties inherits from messages_en.properties");
        System.out.println("which inherits from messages.properties (base bundle)");
    }

    // Demonstrate resource bundle fallback
    private static void demonstrateResourceBundleFallback() {
        System.out.println("\nResource Bundle Fallback:");

        // In a real application, ResourceBundle.getBundle() follows this search order:
        // 1. bundleName_language_country_variant
        // 2. bundleName_language_country
        // 3. bundleName_language
        // 4. bundleName
        // 5. If not found and language is not "en", try en_US, en, then default

        System.out.println("Fallback sequence for Locale('fr', 'FR', 'PARIS'):");
        System.out.println("1. bundleName_fr_FR_PARIS");
        System.out.println("2. bundleName_fr_FR");
        System.out.println("3. bundleName_fr");
        System.out.println("4. bundleName");
        System.out.println("5. bundleName_en_US (if default locale is not English)");
        System.out.println("6. bundleName_en");

        // Control fallback behavior
        System.out.println("\nControl fallback behavior:");
        System.out.println("ResourceBundle.getBundle(baseName, locale, control)");
        System.out.println("ResourceBundle.Control.getNoFallbackControl(FORMAT_DEFAULT)");
        System.out.println("- Disables the fallback to the default locale");

        // Cache control
        System.out.println("\nResource bundle caching:");
        System.out.println("ResourceBundle.clearCache() - Clears the bundle cache");
        System.out.println("ResourceBundle.clearCache(ClassLoader) - Clears for specific ClassLoader");

        // In a real application, you might need to reload bundles after changes
        ResourceBundle.clearCache();
        System.out.println("Bundle cache cleared");
    }
}