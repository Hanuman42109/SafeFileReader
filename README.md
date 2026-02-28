# SafeFileReader - Java Safe File Reading Example

A simple Java project demonstrating **secure and safe file reading** practices, including input validation, resource cleanup, and graceful error handling.

---

## Project Structure

```
project/
├── SafeFileReader.java
└── data/
    └── config.txt
```

---

## Prerequisites

- Java JDK 8 or higher installed
- A terminal or command prompt

Check your Java version with:

```bash
java -version
```

If Java is not installed, download it from:
https://www.oracle.com/java/technologies/downloads/

---

## Setup

1. Clone or download this project to your local machine.
2. Create a folder called `data` in the same directory as `SafeFileReader.java`.
3. Inside the `data` folder, create a file called `config.txt` and add any text content to it.

---

## How to Compile

Open a terminal, navigate to the project folder, and run:

```bash
javac SafeFileReader.java
```

This will generate a `SafeFileReader.class` file in the same directory.

---

## How to Run

```bash
java SafeFileReader
```

---

## Expected Output

If the file is found and read successfully:

```
File contents:
whatever text you wrote in config.txt
```

If the file is missing or cannot be read:

```
The file could not be loaded. Please check the path and try again.
```