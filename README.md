# XML to JSON Reader

A Java program that converts an XML file to JSON and finds the value of an attribute.

## Requirements

- Java 17 or newer
- Maven (downloads the org.json library). IntelliJ IDEA already includes it.

## Project files

- `src/main/java/Main.java` - the program
- `src/main/resources/XMLResponseData.xml` - the XML response file
- `pom.xml` - the Maven settings and the org.json library

## How to run

IntelliJ IDEA:

1. Open the project folder (the one that contains `pom.xml`).
2. Wait for Maven to finish loading.
3. Open `Main.java` and run `main`.

Terminal, from the project folder:

```
mvn clean compile exec:java -Dexec.mainClass=Main
```

## How it works

- `convertXmlToJson` reads the XML file and converts it to a JSON object.
- `search` looks through the JSON object and returns the first match. It finds normal
  attributes such as `DecisionFlowId`, and results saved as a `Name` and `Value` pair
  such as `SCORE`.
- If the attribute does not exist, the program prints `Not found`. Names are case-sensitive.

## Example

```
Enter attribute name: DecisionFlowId
Value = 12
Search again? (Y/N): Y
Enter attribute name: SCORE
Value = 301
Search again? (Y/N): N
```
