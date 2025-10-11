-- Update the Compiling and packaging modules topic to use CompilingAndPackagingModules.md instead of Java class
UPDATE topics 
SET example_file = 'CompilingAndPackagingModules.md' 
WHERE objective_id = 7 
AND letter = 'D' 
AND name = 'Compiling and packaging modules';
