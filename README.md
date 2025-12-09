Selenium Java Framework (Sample)
--------------------------------

Structure:
 - src/test/java/com/framework/core    -> framework core (BaseTest, DriverFactory)
 - src/test/java/com/framework/pages   -> Page Objects
 - src/test/java/com/framework/tests   -> Test classes
 - src/test/java/com/framework/utils   -> Utilities (Waits, Config)
 - src/test/resources                  -> config.properties
 - testng.xml                          -> TestNG suite

How to run:
 - mvn clean test

Notes:
 - Update config.properties for baseUrl and browser
 