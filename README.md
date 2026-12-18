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
- Bash

## Getting Started

### Prerequisites

- JDK 25
- Apache Maven
- Git
- Linux with Bash (for the installation script)

### Instalation

Clone the repository:

```bash
git clone https://github.com/Shamoleambo/task_tracker_java.git
cd task_tracker_java
```

Compile and package the project into an executable JAR:

```bash
mvn clean package
```

Install the application:

```bash
bash install.sh
```

The installation script installs the executable launcher and the JAR
in the following directories:

~/.local/
├── bin/
│   └── task-cli
└── share/
└── task-cli/
└── task-cli.jar

No administrator privileges are required.

If `~/.local/bin` is not already in your `PATH`, add the following line to your `~/.bashrc`:

```bash
export PATH="$HOME/.local/bin:$PATH"
```

Reload your Bash configuration:

```bash
source ~/.bashrc
```

### Running the Application

From the root directory of the project, run:

```bash
java -cp target/classes TaskCLIApp <command> [arguments]
```

## Usage

### Add a task

```bash
task-cli add "Study Java"
```

### Update a task

```bash
task-cli update 1 "Study Java Streams"
```

### Mark a task as in progress

```bash
task-cli mark-in-progress 1
```

### Mark a task as done

```bash
task-cli mark-done 1
```

### List tasks

```bash
# List all tasks
task-cli TaskCLIApp list

# List pending tasks
task-cli list todo

# List tasks in progress
task-cli list in-progress

# List completed tasks
task-cli list done
```

### Delete a task

```bash
task-cli delete 1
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
├── task-cli
└── install.sh
```

| Component | Responsibility |
| --- | --- |
| `TaskCLIApp` | Application entry point, command parsing and user interaction. |
| `TaskManager` | Task management, searching and file persistence. |
| `Task` | Task properties, state changes and JSON serialization/deserialization. |
| `Status` | Enum representing the available task statuses. |
| `pom.xml` | Maven project and Java compiler configuration. |
|`task-cli`|Bash launcher that forwards command-line arguments to the JAR.|
|`install.sh`|Installs the launcher and the executable JAR for the current user.|


## Data Persistence

Tasks are stored in a `tasks.json` file in the current working directory.

Each directory has its own independent task list. For example:

```bash
cd ~/Videos
task-cli add "Edit a video"

cd ~/Music
task-cli add "Listen to a new album"
```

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