# Number Range Serializer

This project provides a utility to compress a list of numbers into a comma-delimited string, grouping sequential numbers into ranges. 

## Features

- Compresses a list of integers into a formatted string.
- Groups sequential numbers into ranges for better readability.

## Getting Started

### Prerequisites

- Java 8 or higher
- Maven

### Building the Project

To build the project, navigate to the project directory and run:

```
mvn clean install
```

### Running the Application

To run the application, you can use the following command:

```
mvn exec:java -Dexec.mainClass="com.example.ranger.impl.RangeCompressorImpl"
```

### Running Tests

To run the unit tests, use the following command:

```
mvn test
```

## Usage

You can use the `RangeCompressor` interface to compress a list of numbers. Here is an example of how to use it:

```java
RangeCompressor compressor = new RangeCompressorImpl();
String result = compressor.compress(Arrays.asList(1, 2, 3, 5, 6, 7, 9));
System.out.println(result); // Output: "1-3, 5-7, 9"
```

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.