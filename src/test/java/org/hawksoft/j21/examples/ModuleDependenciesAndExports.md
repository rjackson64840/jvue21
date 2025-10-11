# Module Dependencies and Exports

This guide explains how modules depend on each other and control access to their packages in the Java Module System.

## Module Structure

A typical multi-module application might have this structure:
- `com.example.core`: Core functionality and utilities
- `com.example.feature`: Feature implementations using the core
- `com.example.app`: Main application using features and core

Each module has its own `module-info.java` file defining:
- What it requires (dependencies)
- What it exports (public API)

## Module Dependencies

Module dependencies are declared using `requires`:

### Core module (com.example.core):
```java
module com.example.core {
    exports com.example.core.api;
    exports com.example.core.util;
    requires transitive java.logging;  // Transitive dependency
}
```

### Feature module (com.example.feature):
```java
module com.example.feature {
    requires com.example.core;  // Depends on core module
    exports com.example.feature.api;
    exports com.example.feature.admin to com.example.admin;  // Qualified export
}
```

### Application module (com.example.app):
```java
module com.example.app {
    requires com.example.core;
    requires com.example.feature;
}
```

## Exports

Modules control access to their packages using `exports`:

### Regular exports - accessible to all modules:
```java
exports com.example.core.api;
exports com.example.core.util;
```

### Qualified exports - accessible only to specific modules:
```java
exports com.example.feature.admin to com.example.admin;
```

### Non-exported packages are encapsulated within the module:
```java
package com.example.core.internal;  // Not exported, only accessible within the module
```

## Module Interactions

### Feature module can access exported packages from Core module:
```java
import com.example.core.api.CoreService;  // Accessible because it's exported
import com.example.core.util.CoreUtils;   // Accessible because it's exported
```

### Feature module cannot access internal packages from Core module:
```java
// import com.example.core.internal.CoreImplementation;  // Error: package not exported
```

### Application module can access:
```java
import com.example.core.api.CoreService;       // From core module
import com.example.feature.api.FeatureService; // From feature module
import java.util.logging.Logger;               // From transitive dependency
```

### Application module cannot access:
```java
// import com.example.core.internal.*;         // Not exported
// import com.example.feature.admin.*;         // Qualified export to admin module only
```

### Transitive dependencies example:
- `com.example.core` requires transitive `java.logging`
- `com.example.app` requires `com.example.core`
- Therefore, `com.example.app` can use `java.logging` without explicitly requiring it