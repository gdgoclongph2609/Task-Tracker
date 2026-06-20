# Task Tracker CLI

A simple Command Line Interface (CLI) application built with Java to manage tasks.

This project allows users to create, update, delete, and track tasks directly from the terminal while storing data locally.

---

## Features

* Add a new task
* Update existing tasks
* Delete tasks
* Mark tasks as done
* Mark tasks as in progress
* List all tasks
* Save tasks locally
* Load tasks automatically when reopening

---

## Project Structure

```plaintext
TaskTrackerCLI/
│
├── Task.java
├── FileHandler.java
├── TaskManager.java
├── Main.java
└── tasks.json
```

### Description

* `Task.java`

    * Represents a task object.

* `TaskManager.java`

    * Handles task operations.

* `FileHandler.java`

    * Handles reading and writing task data.

* `Main.java`

    * Entry point of the application.

* `tasks.json`

    * Stores task data.

---

## Task Properties

Each task contains:

```plaintext
id
description
status
```

Example:

```plaintext
1;Buy milk;done
2;Study Java;todo
```

---

## Requirements

* Java 17+
* IntelliJ IDEA (recommended)

Check version:

```bash
java --version
```

---

## Compile

```bash
javac *.java
```

---

## Run

```bash
java Main
```

---

## Example Output

```plaintext
1;Buy milk;done
2;Study OOP;todo
```

---

## Supported Operations

### Add Task

```java
manager.addTask("Buy milk");
```

---

### Update Task

```java
manager.updateTask(
    1,
    "Buy groceries"
);
```

---

### Delete Task

```java
manager.deleteTask(1);
```

---

### Mark Task Done

```java
manager.markDone(1);
```

---

### Mark Task In Progress

```java
manager.markInProgress(1);
```

---

### List Tasks

```java
manager.listTasks();
```

---

## Future Improvements

* Convert file format to real JSON
* Add createdAt and updatedAt
* Add command-line arguments
* Improve error handling
* Generate unique IDs
* Filter tasks by status
* Add unit tests

---

## Learning Outcomes

This project practices:

* Object-Oriented Programming (OOP)
* Java Collections
* File Handling
* CLI Design
* Basic Software Architecture

---

Created for learning and backend practice.
