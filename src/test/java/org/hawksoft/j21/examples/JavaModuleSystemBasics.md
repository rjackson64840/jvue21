# Java Module System Basics

This guide provides an overview of the Java Module System, introduced in Java 9 as Project Jigsaw.

## Module Declaration

A module is declared in a file named `module-info.java` at the root of the module:

```java
module com.example.myapp {
    // Module directives go here
}
```

Module directives include:
- `requires`: dependencies on other modules
- `exports`: packages made accessible to other modules
- `opens`: packages opened for reflection
- `uses`: services consumed by this module
- `provides`: services provided by this module

## Module Dependencies

Modules declare dependencies using `requires`:

```java
requires java.base;  // Implicitly required, can be omitted
requires java.sql;   // Standard dependency
requires transitive java.logging;  // Transitive dependency
```

Transitive dependencies are re-exported to modules that depend on this module.
For example, if module A requires transitive B, and module C requires A,
then module C implicitly requires B as well.

## Exports and Opens

Modules control access to their packages:

### Exports
Makes packages accessible at compile-time and runtime:

```java
exports com.example.myapp.api;  // Exported to all modules
exports com.example.myapp.util to com.example.client;  // Qualified export
```

### Opens
Makes packages accessible via reflection at runtime:

```java
opens com.example.myapp.model;  // Opened to all modules
opens com.example.myapp.config to com.example.admin;  // Qualified open
```

By default, packages in a module are not accessible to other modules.

## Services

The module system supports service-oriented design:

### Service Consumption

```java
uses com.example.myapp.spi.PaymentProcessor;
```

This allows the module to use implementations of PaymentProcessor via `ServiceLoader.load(PaymentProcessor.class)`.

### Service Provision

```java
provides com.example.myapp.spi.PaymentProcessor
    with com.example.myapp.payment.CreditCardProcessor;
```

This registers CreditCardProcessor as an implementation of PaymentProcessor.

### Example Service Interface and Implementation

```java
public interface PaymentProcessor {
    boolean processPayment(double amount);
}

public class CreditCardProcessor implements PaymentProcessor {
    @Override
    public boolean processPayment(double amount) {
        // Implementation details
        return true;
    }
}
```