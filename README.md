# Task Tracker CLI

A simple command-line application for creating, managing, and tracking tasks. Tasks are persisted locally in a JSON file, without relying on external libraries or databases

This project is based on the [Task Tracker challenge from roadmap.sh](https://roadmap.sh/projects/task-tracker).

## Features

- Create new tasks.
- Update existing task descriptions.
- Delete tasks by ID.
- Mark tasks as in progress or done.
- List all tasks or filter them by status.
- Track task creation and last update timestamps.
- Persists tasks locally between executions.

## Technologies

- Java 25
- Apache Maven
- Java Standard Library
- JSON
- Git

## Getting Started

### Prerequisites

- JDK 25
- Apache Maven
- Git

### Instalation

Clone the repository:

```bash
mvn compile
```

### Running the Application

From the root directory of the project, run:

```bash
java -cp target/classes TaskCLIApp <command> [arguments]
```

## Usage

### Add a task

```bash
java -cp target/classes TaskCLIApp add "Study Java"
```

### Update a task

```bash
java -cp target/classes TaskCLIApp update 1 "Study Java Streams"
```

### Mark a task as in progress

```bash
java -cp target/classes TaskCLIApp mark-in-progress 1
```

### Mark a task as done

```bash
java -cp target/classes TaskCLIApp mark-done 1
```

### List tasks

```bash
# List all tasks
java -cp target/classes TaskCLIApp list

# List pending tasks
java -cp target/classes TaskCLIApp list todo

# List tasks in progress
java -cp target/classes TaskCLIApp list in-progress

# List completed tasks
java -cp target/classes TaskCLIApp list done
```

### Delete a task

```bash
java -cp target/classes TaskCLIApp delete 1
```

## Project Structure

```text
task_tracker_java/
├── src/
│   └── main/
│       └── java/
│           ├── Status.java
│           ├── Task.java
│           ├── TaskCLIApp.java
│           └── TaskManager.java
├── .gitignore
├── pom.xml
└── README.md
```

| Component | Responsibility |
| --- | --- |
| `TaskCLIApp` | Application entry point, command parsing and user interaction. |
| `TaskManager` | Task management, searching and file persistence. |
| `Task` | Task properties, state changes and JSON serialization/deserialization. |
| `Status` | Enum representing the available task statuses. |
| `pom.xml` | Maven project and Java compiler configuration. |


## Data Persistence

Tasks are stored in a `tasks.json` file in the current working directory.

Each task contains the following properties:

|Property   |Description    |
|---        |---            |
|`id`|Numeric task identifier.|
|`description`|Description of the task.|
|`status`|Current task status.|
|`createdAt`|Task creation date and time.|
|`updatedAt`|Task modification date and time.|

Example:

```json
[
  {
    "id": "1",
    "description": "Study java",
    "status": "Todo",
    "createdAt": "2026-12-17T14-30-00",
    "updatedAt": "2026-12-17T14-35-00"
  }
]
```

Serialization, and deserialization and file handling are implemented using the Java Standard Library, without third-party dependencies.