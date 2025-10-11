# Services in the Module System

This guide explains how to use the Service Provider Interface (SPI) pattern with the Java Module System to create loosely coupled, extensible applications.

## Service Provider Interface (SPI)

The SPI defines the contract that service providers must implement:

### SPI Module (com.example.payment.spi):
```java
module com.example.payment.spi {
    exports com.example.payment.spi;
}
```

### Service Interface:
```java
package com.example.payment.spi;

public interface PaymentProcessor {
    String getName();
    boolean processPayment(double amount, String currency);
    boolean supportsRefunds();
}
```

## Service Providers

Service providers implement the SPI and register themselves in their module-info.java:

### Credit Card Provider Module:
```java
module com.example.payment.creditcard {
    requires com.example.payment.spi;

    // Provides implementation of the service
    provides com.example.payment.spi.PaymentProcessor
        with com.example.payment.creditcard.CreditCardProcessor;
}
```

### Implementation example:
```java
package com.example.payment.creditcard;

import com.example.payment.spi.PaymentProcessor;

public class CreditCardProcessor implements PaymentProcessor {
    @Override
    public String getName() {
        return "Credit Card";
    }

    @Override
    public boolean processPayment(double amount, String currency) {
        System.out.println("Processing credit card payment of " + 
            amount + " " + currency);
        // Implementation details
        return true;
    }

    @Override
    public boolean supportsRefunds() {
        return true;
    }
}
```

### Another Provider Module (PayPal):
```java
module com.example.payment.paypal {
    requires com.example.payment.spi;

    // Provides another implementation of the service
    provides com.example.payment.spi.PaymentProcessor
        with com.example.payment.paypal.PayPalProcessor;
}
```

## Service Consumer

Service consumers declare that they use a service in their module-info.java:

### Application Module (Service Consumer):
```java
module com.example.payment.app {
    requires com.example.payment.spi;

    // Declares that this module uses the PaymentProcessor service
    uses com.example.payment.spi.PaymentProcessor;
}
```

## Service Discovery

Service consumers discover and use service implementations at runtime:

### Using ServiceLoader to discover implementations:
```java
package com.example.payment.app;

import com.example.payment.spi.PaymentProcessor;
import java.util.ServiceLoader;
import java.util.List;
import java.util.stream.Collectors;

public class PaymentService {
    private final List<PaymentProcessor> paymentProcessors;

    public PaymentService() {
        // Load all available payment processors using ServiceLoader
        ServiceLoader<PaymentProcessor> serviceLoader = 
            ServiceLoader.load(PaymentProcessor.class);

        // Convert to a List for easier access
        paymentProcessors = StreamSupport
            .stream(serviceLoader.spliterator(), false)
            .collect(Collectors.toList());
    }

    public List<PaymentProcessor> getAvailableProcessors() {
        return paymentProcessors;
    }
}
```

## Key Benefits of the Service Provider Interface Pattern

1. Loose coupling between service providers and consumers
2. Dynamic discovery of implementations at runtime
3. Ability to add new implementations without modifying consumer code
4. Strong encapsulation of implementation details