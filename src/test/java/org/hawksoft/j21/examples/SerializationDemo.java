// Topic B: Object serialization

package org.hawksoft.j21.examples;

import java.io.*;
import java.util.*;

public class SerializationDemo {
    public static void main(String[] args) {
        // Basic serialization and deserialization
        demonstrateBasicSerialization();

        // Serialization with inheritance
        demonstrateInheritanceSerialization();

        // Customizing serialization
        demonstrateCustomSerialization();

        // Serialization with transient fields
        demonstrateTransientFields();

        // Serialization with readObject and writeObject
        demonstrateReadWriteObject();

        // Serialization with readResolve and writeReplace
        demonstrateReadResolveWriteReplace();

        // Externalizable interface
        demonstrateExternalizable();

        // SerialVersionUID
        demonstrateSerialVersionUID();
    }

    // Demonstrate basic serialization and deserialization
    private static void demonstrateBasicSerialization() {
        System.out.println("\nBasic Serialization and Deserialization:");

        // Create objects to serialize
        Person person = new Person("John Doe", 30);
        List<String> hobbies = new ArrayList<>(Arrays.asList("Reading", "Hiking", "Cooking"));

        // Serialize objects
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("person.ser"))) {
            // Write objects to file
            oos.writeObject(person);
            oos.writeObject(hobbies);

            System.out.println("Objects serialized:");
            System.out.println("- " + person);
            System.out.println("- " + hobbies);
        } catch (IOException e) {
            System.out.println("Error serializing objects: " + e.getMessage());
        }

        // Deserialize objects
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("person.ser"))) {
            // Read objects from file
            Person deserializedPerson = (Person) ois.readObject();
            @SuppressWarnings("unchecked")
            List<String> deserializedHobbies = (List<String>) ois.readObject();

            System.out.println("\nObjects deserialized:");
            System.out.println("- " + deserializedPerson);
            System.out.println("- " + deserializedHobbies);

            // Verify objects are equal but not the same instance
            System.out.println("\nVerification:");
            System.out.println("Person equals: " + person.equals(deserializedPerson));
            System.out.println("Person same instance: " + (person == deserializedPerson));
            System.out.println("Hobbies equals: " + hobbies.equals(deserializedHobbies));
            System.out.println("Hobbies same instance: " + (hobbies == deserializedHobbies));
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error deserializing objects: " + e.getMessage());
        }
    }

    // Demonstrate serialization with inheritance
    private static void demonstrateInheritanceSerialization() {
        System.out.println("\nSerialization with Inheritance:");

        // Create an object with inheritance
        Employee employee = new Employee("Jane Smith", 35, "Software Engineer", 75000);

        // Serialize the object
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("employee.ser"))) {
            oos.writeObject(employee);
            System.out.println("Employee serialized: " + employee);
        } catch (IOException e) {
            System.out.println("Error serializing employee: " + e.getMessage());
        }

        // Deserialize the object
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("employee.ser"))) {
            Employee deserializedEmployee = (Employee) ois.readObject();
            System.out.println("Employee deserialized: " + deserializedEmployee);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error deserializing employee: " + e.getMessage());
        }
    }

    // Demonstrate customizing serialization
    private static void demonstrateCustomSerialization() {
        System.out.println("\nCustomizing Serialization:");

        // Create an object with custom serialization
        BankAccount account = new BankAccount("123456789", "John Doe", 1000.0);

        // Serialize the object
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("account.ser"))) {
            oos.writeObject(account);
            System.out.println("Bank account serialized: " + account);
        } catch (IOException e) {
            System.out.println("Error serializing bank account: " + e.getMessage());
        }

        // Deserialize the object
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("account.ser"))) {
            BankAccount deserializedAccount = (BankAccount) ois.readObject();
            System.out.println("Bank account deserialized: " + deserializedAccount);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error deserializing bank account: " + e.getMessage());
        }
    }

    // Demonstrate serialization with transient fields
    private static void demonstrateTransientFields() {
        System.out.println("\nSerialization with Transient Fields:");

        // Create an object with transient fields
        UserProfile profile = new UserProfile("user123", "password123", "John Doe");

        // Serialize the object
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("profile.ser"))) {
            oos.writeObject(profile);
            System.out.println("User profile serialized: " + profile);
        } catch (IOException e) {
            System.out.println("Error serializing user profile: " + e.getMessage());
        }

        // Deserialize the object
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("profile.ser"))) {
            UserProfile deserializedProfile = (UserProfile) ois.readObject();
            System.out.println("User profile deserialized: " + deserializedProfile);
            System.out.println("Note that the password is null after deserialization");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error deserializing user profile: " + e.getMessage());
        }
    }

    // Demonstrate serialization with readObject and writeObject
    private static void demonstrateReadWriteObject() {
        System.out.println("\nSerialization with readObject and writeObject:");

        // Create an object with custom readObject and writeObject
        PasswordManager passwordManager = new PasswordManager("user123", "password123");

        // Serialize the object
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("password.ser"))) {
            oos.writeObject(passwordManager);
            System.out.println("Password manager serialized: " + passwordManager);
        } catch (IOException e) {
            System.out.println("Error serializing password manager: " + e.getMessage());
        }

        // Deserialize the object
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("password.ser"))) {
            PasswordManager deserializedManager = (PasswordManager) ois.readObject();
            System.out.println("Password manager deserialized: " + deserializedManager);
            System.out.println("Password was encrypted during serialization and decrypted during deserialization");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error deserializing password manager: " + e.getMessage());
        }
    }

    // Demonstrate serialization with readResolve and writeReplace
    private static void demonstrateReadResolveWriteReplace() {
        System.out.println("\nSerialization with readResolve and writeReplace:");

        // Create a singleton object
        Singleton singleton = Singleton.getInstance();
        singleton.setData("Original singleton data");

        // Serialize the object
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("singleton.ser"))) {
            oos.writeObject(singleton);
            System.out.println("Singleton serialized: " + singleton);
        } catch (IOException e) {
            System.out.println("Error serializing singleton: " + e.getMessage());
        }

        // Modify the singleton
        singleton.setData("Modified singleton data");

        // Deserialize the object
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("singleton.ser"))) {
            Singleton deserializedSingleton = (Singleton) ois.readObject();
            System.out.println("Singleton deserialized: " + deserializedSingleton);
            System.out.println("Same instance: " + (singleton == deserializedSingleton));
            System.out.println("Data: " + deserializedSingleton.getData());
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error deserializing singleton: " + e.getMessage());
        }
    }

    // Demonstrate Externalizable interface
    private static void demonstrateExternalizable() {
        System.out.println("\nExternalizable Interface:");

        // Create an Externalizable object
        ExternalizableUser user = new ExternalizableUser("john.doe", "John Doe", 30);

        // Serialize the object
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("external.ser"))) {
            oos.writeObject(user);
            System.out.println("Externalizable user serialized: " + user);
        } catch (IOException e) {
            System.out.println("Error serializing externalizable user: " + e.getMessage());
        }

        // Deserialize the object
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("external.ser"))) {
            ExternalizableUser deserializedUser = (ExternalizableUser) ois.readObject();
            System.out.println("Externalizable user deserialized: " + deserializedUser);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error deserializing externalizable user: " + e.getMessage());
        }
    }

    // Demonstrate serialVersionUID
    private static void demonstrateSerialVersionUID() {
        System.out.println("\nSerialVersionUID:");

        // Create an object with explicit serialVersionUID
        VersionedClass versionedObject = new VersionedClass("Original version");

        // Serialize the object
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("versioned.ser"))) {
            oos.writeObject(versionedObject);
            System.out.println("Versioned object serialized: " + versionedObject);
        } catch (IOException e) {
            System.out.println("Error serializing versioned object: " + e.getMessage());
        }

        // Deserialize the object
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("versioned.ser"))) {
            VersionedClass deserializedObject = (VersionedClass) ois.readObject();
            System.out.println("Versioned object deserialized: " + deserializedObject);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error deserializing versioned object: " + e.getMessage());
        }

        System.out.println("\nImportance of serialVersionUID:");
        System.out.println("1. Ensures version compatibility between serialized objects");
        System.out.println("2. Without it, any change to the class structure can break deserialization");
        System.out.println("3. Should be explicitly defined for all Serializable classes");
        System.out.println("4. Can be generated using 'serialver' tool");
    }

    // Serializable classes

    // Basic serializable class
    static class Person implements Serializable {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Person person = (Person) obj;
            return age == person.age && Objects.equals(name, person.name);
        }
    }

    // Serializable class with inheritance
    static class Employee extends Person {
        private String position;
        private double salary;

        public Employee(String name, int age, String position, double salary) {
            super(name, age);
            this.position = position;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return "Employee{" + super.toString() + ", position='" + position + 
                   "', salary=" + salary + "}";
        }
    }

    // Serializable class with custom serialization
    static class BankAccount implements Serializable {
        private String accountNumber;
        private String ownerName;
        private double balance;

        public BankAccount(String accountNumber, String ownerName, double balance) {
            this.accountNumber = accountNumber;
            this.ownerName = ownerName;
            this.balance = balance;
        }

        // Custom serialization
        private void writeObject(ObjectOutputStream out) throws IOException {
            // Mask part of the account number for security
            String maskedAccountNumber = "XXXX" + accountNumber.substring(4);

            // Write a "custom" format
            out.writeObject(maskedAccountNumber);
            out.writeObject(ownerName);
            out.writeDouble(balance);

            System.out.println("Custom writeObject called, masking account number");
        }

        // Custom deserialization
        private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
            // Read in the same order as written
            accountNumber = (String) in.readObject();
            ownerName = (String) in.readObject();
            balance = in.readDouble();

            // Validate the data
            if (balance < 0) {
                throw new IOException("Invalid balance: " + balance);
            }

            System.out.println("Custom readObject called, validating balance");
        }

        @Override
        public String toString() {
            return "BankAccount{accountNumber='" + accountNumber + 
                   "', ownerName='" + ownerName + "', balance=" + balance + "}";
        }
    }

    // Serializable class with transient fields
    static class UserProfile implements Serializable {
        private String username;
        private transient String password;  // Transient field - not serialized
        private String fullName;

        public UserProfile(String username, String password, String fullName) {
            this.username = username;
            this.password = password;
            this.fullName = fullName;
        }

        @Override
        public String toString() {
            return "UserProfile{username='" + username + 
                   "', password='" + password + "', fullName='" + fullName + "'}";
        }
    }

    // Serializable class with readObject and writeObject
    static class PasswordManager implements Serializable {
        private String username;
        private String password;

        public PasswordManager(String username, String password) {
            this.username = username;
            this.password = password;
        }

        private void writeObject(ObjectOutputStream out) throws IOException {
            // Custom serialization with encryption
            out.writeObject(username);

            // "Encrypt" the password (simple XOR for demonstration)
            String encryptedPassword = encrypt(password);
            out.writeObject(encryptedPassword);

            System.out.println("Password encrypted during serialization");
        }

        private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
            // Custom deserialization with decryption
            username = (String) in.readObject();

            // Decrypt the password
            String encryptedPassword = (String) in.readObject();
            password = decrypt(encryptedPassword);

            System.out.println("Password decrypted during deserialization");
        }

        // Simple "encryption" (XOR with a fixed key)
        private String encrypt(String input) {
            return xorString(input, "KEY");
        }

        // Simple "decryption" (XOR with the same key)
        private String decrypt(String input) {
            return xorString(input, "KEY");
        }

        private String xorString(String input, String key) {
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < input.length(); i++) {
                result.append((char) (input.charAt(i) ^ key.charAt(i % key.length())));
            }
            return result.toString();
        }

        @Override
        public String toString() {
            return "PasswordManager{username='" + username + 
                   "', password='" + password + "'}";
        }
    }

    // Serializable singleton with readResolve
    static class Singleton implements Serializable {
        private static final long serialVersionUID = 1L;
        private static final Singleton INSTANCE = new Singleton();

        private String data;

        private Singleton() {
            // Private constructor
        }

        public static Singleton getInstance() {
            return INSTANCE;
        }

        public String getData() {
            return data;
        }

        public void setData(String data) {
            this.data = data;
        }

        // This method is called during deserialization
        // It ensures that the singleton pattern is maintained
        private Object readResolve() {
            // Return the singleton instance instead of the deserialized object
            System.out.println("readResolve called, returning singleton instance");
            return INSTANCE;
        }

        @Override
        public String toString() {
            return "Singleton{data='" + data + "'}";
        }
    }

    // Externalizable class
    static class ExternalizableUser implements Externalizable {
        private String username;
        private String fullName;
        private int age;

        // Required no-arg constructor for Externalizable
        public ExternalizableUser() {
            System.out.println("ExternalizableUser no-arg constructor called");
        }

        public ExternalizableUser(String username, String fullName, int age) {
            this.username = username;
            this.fullName = fullName;
            this.age = age;
        }

        @Override
        public void writeExternal(ObjectOutput out) throws IOException {
            // Explicitly write each field
            out.writeObject(username);
            out.writeObject(fullName);
            out.writeInt(age);

            System.out.println("writeExternal called");
        }

        @Override
        public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
            // Read in the same order as written
            username = (String) in.readObject();
            fullName = (String) in.readObject();
            age = in.readInt();

            System.out.println("readExternal called");
        }

        @Override
        public String toString() {
            return "ExternalizableUser{username='" + username + 
                   "', fullName='" + fullName + "', age=" + age + "}";
        }
    }

    // Class with explicit serialVersionUID
    static class VersionedClass implements Serializable {
        // Explicitly define serialVersionUID
        private static final long serialVersionUID = 1234567890L;

        private String data;

        public VersionedClass(String data) {
            this.data = data;
        }

        @Override
        public String toString() {
            return "VersionedClass{data='" + data + "', serialVersionUID=" + 
                   serialVersionUID + "}";
        }
    }
}
