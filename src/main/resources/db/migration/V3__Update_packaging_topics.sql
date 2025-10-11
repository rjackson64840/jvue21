-- Update all packaging and deploying Java code topics to use .md files instead of .java files

-- Update the Java Module System basics topic
UPDATE topics 
SET example_file = 'JavaModuleSystemBasics.md' 
WHERE objective_id = 7 
AND letter = 'A' 
AND name = 'Java Module System basics';

-- Update the Module dependencies and exports topic
UPDATE topics 
SET example_file = 'ModuleDependenciesAndExports.md' 
WHERE objective_id = 7 
AND letter = 'B' 
AND name = 'Module dependencies and exports';

-- Update the Services in the module system topic
UPDATE topics 
SET example_file = 'ServicesInTheModuleSystem.md' 
WHERE objective_id = 7 
AND letter = 'C' 
AND name = 'Services in the module system';

-- Note: The Compiling and packaging modules topic was already updated in V2__Update_compiling_modules_topic.sql