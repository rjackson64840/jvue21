-- Create objectives table
CREATE TABLE IF NOT EXISTS objectives (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT NOT NULL
);

-- Create notes table
CREATE TABLE IF NOT EXISTS notes (
    id SERIAL PRIMARY KEY,
    objective_id BIGINT NOT NULL REFERENCES objectives(id) ON DELETE CASCADE,
    content TEXT NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- Create topics table
CREATE TABLE IF NOT EXISTS topics (
    id SERIAL PRIMARY KEY,
    objective_id BIGINT NOT NULL REFERENCES objectives(id) ON DELETE CASCADE,
    letter VARCHAR(10) NOT NULL,
    name VARCHAR(255) NOT NULL,
    example_file VARCHAR(255) NOT NULL,
    example_code TEXT
);

-- Create indexes
CREATE INDEX IF NOT EXISTS idx_notes_objective_id ON notes(objective_id);
CREATE INDEX IF NOT EXISTS idx_topics_objective_id ON topics(objective_id);

-- Insert Oracle Java SE 21 Developer Professional exam objectives
-- Handling Date, Time, Text, Numeric and Boolean Values
INSERT INTO objectives (title, description) VALUES 
('Handling Date, Time, Text, Numeric and Boolean Values', 'Use primitives and wrapper classes. Evaluate arithmetic and boolean expressions, using the Math API and by applying precedence rules, type conversions, and casting.
Manipulate text, including text blocks, using String and StringBuilder classes.
Manipulate date, time, duration, period, instant and time-zone objects including daylight saving time using Date-Time API.');

-- Controlling Program Flow
INSERT INTO objectives (title, description) VALUES 
('Controlling Program Flow', 'Create program flow control constructs including if/else, switch statements and expressions, loops, and break and continue statements.');

-- Using Object-Oriented Concepts in Java
INSERT INTO objectives (title, description) VALUES 
('Using Object-Oriented Concepts in Java', 'Declare and instantiate Java objects including nested class objects, and explain the object life-cycle including creation, reassigning references, and garbage collection.
Create classes and records, and define and use instance and static fields and methods, constructors, and instance and static initializers.
Implement overloaded methods, including var-arg methods.
Understand variable scopes, apply encapsulation, and create immutable objects. Use local variable type inference.
Implement inheritance, including abstract and sealed types as well as record classes. Override methods, including that of the Object class. Implement polymorphism and differentiate between object type and reference type. Perform reference type casting, identify object types using the instanceof operator, and pattern matching with the instanceof operator and the switch construct.
Create and use interfaces, identify functional interfaces, and utilize private, static, and default interface methods.
Create and use enum types with fields, methods, and constructors.');

-- Handling Exceptions
INSERT INTO objectives (title, description) VALUES 
('Handling Exceptions', 'Handle exceptions using try/catch/finally, try-with-resources, and multi-catch blocks, including custom exceptions.');

-- Working with Arrays and Collections
INSERT INTO objectives (title, description) VALUES 
('Working with Arrays and Collections', 'Create arrays, List, Set, Map and Deque collections, and add, remove, update, retrieve and sort their elements.');

-- Working with Streams and Lambda expressions
INSERT INTO objectives (title, description) VALUES 
('Working with Streams and Lambda expressions', 'Use Java object and primitive Streams, including lambda expressions implementing functional interfaces, to create, filter, transform, process, and sort data.
Perform decomposition, concatenation, and reduction, and grouping and partitioning on sequential and parallel streams.');

-- Packaging and Deploying Java Code
INSERT INTO objectives (title, description) VALUES 
('Packaging and Deploying Java Code', 'Define modules and expose module content, including that by reflection, and declare module dependencies, define services, providers, and consumers.
Compile Java code, create modular and non-modular jars, runtime images, and implement migration to modules using unnamed and automatic modules.');

-- Managing Concurrent Code Execution
INSERT INTO objectives (title, description) VALUES 
('Managing Concurrent Code Execution', 'Create both platform and virtual threads. Use both Runnable and Callable objects, manage the thread lifecycle, and use different Executor services and concurrent API to run tasks.
Develop thread-safe code, using locking mechanisms and concurrent API.
Process Java collections concurrently and utilize parallel streams.');

-- Using Java I/O API
INSERT INTO objectives (title, description) VALUES 
('Using Java I/O API', 'Read and write console and file data using I/O streams.
Serialize and de-serialize Java objects.
Construct, traverse, create, read, and write Path objects and their properties using the java.nio.file API.');

-- Implementing Localization
INSERT INTO objectives (title, description) VALUES 
('Implementing Localization', 'Implement localization using locales and resource bundles. Parse and format messages, dates, times, and numbers, including currency and percentage values.');

-- Insert topics for Objective 1: Handling Date, Time, Text, Numeric and Boolean Values
INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (1, 'A', 'Primitive types and their wrapper classes', 'PrimitivesAndWrappersDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (1, 'B', 'Arithmetic and boolean expressions', 'ArithmeticAndBooleanExpressionsDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (1, 'C', 'Math API', 'MathAPIDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (1, 'D', 'Type conversion and casting', 'TypeConversionDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (1, 'E', 'String manipulation', 'StringManipulationDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (1, 'F', 'StringBuilder', 'StringBuilderDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (1, 'G', 'Date-Time API basics', 'DateTimeAPIDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (1, 'H', 'Duration and Period', 'DurationAndPeriodDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (1, 'I', 'Time zones and daylight saving time', 'TimeZonesDemo.java');

-- Insert topics for Objective 2: Controlling Program Flow
INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (2, 'A', 'If/else statements', 'IfElseDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (2, 'B', 'Switch statements and expressions', 'SwitchDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (2, 'C', 'Loops (for, enhanced for, while, do-while)', 'LoopsDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (2, 'D', 'Break and continue statements', 'BreakContinueDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (2, 'E', 'Labeled statements', 'LabeledStatementsDemo.java');

-- Insert topics for Objective 3: Using Object-Oriented Concepts in Java
INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (3, 'A', 'Object lifecycle and garbage collection', 'LifecycleDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (3, 'B', 'Classes, fields, methods, and constructors', 'ClassDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (3, 'C', 'Method overloading and var-args', 'MethodOverloadingDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (3, 'D', 'Variable scope, encapsulation, and immutability', 'ScopeAndEncapsulationDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (3, 'E', 'Inheritance and polymorphism', 'InheritanceDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (3, 'F', 'Pattern matching with instanceof', 'PatternMatchingDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (3, 'G', 'Interfaces and functional interfaces', 'InterfaceDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (3, 'H', 'Enum types', 'EnumDemo.java');

-- Insert topics for Objective 4: Handling Exceptions
INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (4, 'A', 'Exception handling basics', 'ExceptionHandlingDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (4, 'B', 'Try-with-resources', 'ResourceHandlingDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (4, 'C', 'Multi-catch blocks', 'MultiCatchDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (4, 'D', 'Custom exceptions', 'CustomExceptionDemo.java');

-- Insert topics for Objective 5: Working with Arrays and Collections
INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (5, 'A', 'Arrays', 'ArraysDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (5, 'B', 'List collections', 'ListDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (5, 'C', 'Set collections', 'SetDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (5, 'D', 'Map collections', 'MapDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (5, 'E', 'Deque collections', 'DequeDemo.java');

-- Insert topics for Objective 6: Working with Streams and Lambda expressions
INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (6, 'A', 'Lambda expressions', 'LambdaDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (6, 'B', 'Stream basics', 'StreamDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (6, 'C', 'Advanced stream operations', 'AdvancedStreamDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (6, 'D', 'Parallel streams', 'ParallelStreamDemo.java');

-- Insert topics for Objective 7: Packaging and Deploying Java Code
INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (7, 'A', 'Java Module System basics', 'JavaModuleSystemBasicsDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (7, 'B', 'Module dependencies and exports', 'ModuleDependenciesAndExportsDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (7, 'C', 'Services in the module system', 'ServicesInTheModuleSystemDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (7, 'D', 'Compiling and packaging modules', 'CompilingAndPackagingModulesDemo.java');

-- Insert topics for Objective 8: Managing Concurrent Code Execution
INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (8, 'A', 'Thread basics', 'ThreadBasicsDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (8, 'B', 'Virtual threads', 'VirtualThreadDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (8, 'C', 'Callable and Future', 'CallableFutureDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (8, 'D', 'Executor services', 'ExecutorServiceDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (8, 'E', 'Synchronization', 'SynchronizationDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (8, 'F', 'Concurrent collections', 'ConcurrentCollectionsDemo.java');

-- Insert topics for Objective 9: Using Java I/O API
INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (9, 'A', 'File I/O basics', 'FileIOBasicsDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (9, 'B', 'Serialization', 'SerializationDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (9, 'C', 'Path API', 'PathApiDemo.java');

-- Insert topics for Objective 10: Implementing Localization
INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (10, 'A', 'Localization basics', 'LocalizationDemo.java');

INSERT INTO topics (objective_id, letter, name, example_file)
VALUES (10, 'B', 'Message formatting', 'MessageFormattingDemo.java');