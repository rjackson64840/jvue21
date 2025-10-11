# Compiling and Packaging Modules

This guide provides instructions for compiling, packaging, and running modular Java applications using command-line tools.

## Project Structure

A typical modular project structure:

```
src/
  com.example.core/
    module-info.java
    com/example/core/api/CoreService.java
    com/example/core/util/CoreUtils.java
  com.example.app/
    module-info.java
    com/example/app/Main.java
mods/
  (output directory for compiled modules)
mlib/
  (output directory for modular JARs)
```

## Compiling Modules

Compiling modules using javac:

### Compile the core module:

```bash
javac -d mods/com.example.core \
      --module-source-path src \
      src/com.example.core/module-info.java \
      src/com.example.core/com/example/core/api/CoreService.java \
      src/com.example.core/com/example/core/util/CoreUtils.java
```

### Compile the app module, which depends on the core module:

```bash
javac -d mods/com.example.app \
      --module-source-path src \
      --module-path mods \
      src/com.example.app/module-info.java \
      src/com.example.app/com/example/app/Main.java
```

### Key options:

- `--module-source-path`: Root directory of module sources
- `--module-path`: Location of module dependencies
- `-d`: Output directory for compiled classes

## Creating Modular JARs

Creating modular JARs using jar command:

### Create a JAR for the core module:

```bash
jar --create --file=mlib/com.example.core.jar \
    --module-version=1.0 \
    -C mods/com.example.core .
```

### Create a JAR for the app module with a main class:

```bash
jar --create --file=mlib/com.example.app.jar \
    --main-class=com.example.app.Main \
    --module-version=1.0 \
    -C mods/com.example.app .
```

### Key options:

- `--create`: Create a new JAR file
- `--file`: Specify the JAR file name
- `--module-version`: Specify the module version
- `--main-class`: Specify the main class (for executable JARs)
- `-C dir`: Change to the specified directory

## Running Modular Applications

Running modular applications using java command:

### Run the application directly from compiled classes:

```bash
java --module-path mods -m com.example.app/com.example.app.Main
```

### Run the application from JARs:

```bash
java --module-path mlib -m com.example.app
```

### Key options:

- `--module-path` (or `-p`): Location of application modules
- `--module` (or `-m`): The module and main class to run

## Creating Custom Runtime Images

Creating custom runtime images using jlink:

### Create a custom runtime image containing only the modules needed:

```bash
jlink --module-path mlib:$JAVA_HOME/jmods \
      --add-modules com.example.app \
      --launcher app=com.example.app/com.example.app.Main \
      --output appimage
```

### Run the application from the custom runtime image:

```bash
appimage/bin/app
```

### Key options:

- `--module-path`: Location of application modules and JDK modules
- `--add-modules`: Root modules to include in the image
- `--launcher`: Create a launcher script
- `--output`: Output directory for the runtime image

## Examining Modules

Tools for examining modules and their dependencies:

### List the modules in a modular JAR:

```bash
jar --describe-module --file=mlib/com.example.core.jar
```

### List module dependencies:

```bash
jdeps --module-path mlib mlib/com.example.app.jar
```

### Show module resolution during application startup:

```bash
java --module-path mlib --show-module-resolution -m com.example.app
```

## Working with Automatic Modules

Using non-modular JARs as automatic modules:

### Create a non-modular JAR (will become an automatic module):

```bash
jar --create --file=lib/utils.jar -C classes/utils .
```

### Use the automatic module when compiling:

```bash
javac --module-path lib:mods -d mods/com.example.app \
      src/com.example.app/module-info.java \
      src/com.example.app/com/example/app/Main.java
```

### In module-info.java, reference the automatic module by its derived name:

```java
module com.example.app {
    requires utils;  // Automatic module name derived from JAR filename
}
```

### Automatic modules:

- Are created from non-modular JARs placed on the module path
- Have names derived from the JAR filename
- Can read all other modules
- Export all their packages

## Working with Unnamed Modules

Using the classpath with modular applications:

### Compile a class without modules:

```bash
javac -d classes src/legacy/LegacyClass.java
```

### Create a non-modular JAR:

```bash
jar --create --file=lib/legacy.jar -C classes .
```

### Use the unnamed module on the classpath:

```bash
java --module-path mlib --class-path lib/legacy.jar \
     --module com.example.app/com.example.app.Main
```

### Unnamed modules:

- Contain all code on the classpath
- Can read all other modules
- Cannot be read by named modules by default
- Used for backward compatibility with non-modular code

## Multi-Release JARs

Creating JARs with version-specific implementations:

### Create a multi-release JAR with Java 8 and Java 11 specific code:

```bash
jar --create --file=mlib/multi-release.jar \
    -C classes/base . \
    --release 11 -C classes/java11 .
```

### Multi-release JARs:

- Allow different implementations for different Java versions
- Base directory contains default implementation
- Version-specific directories contain overrides
- JVM automatically selects the appropriate version at runtime