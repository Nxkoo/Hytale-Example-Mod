# Hytale Mod Template

An example mod for Hytale servers, demonstrating how to handle join events and register basic commands with title
display.

## 📋 Features

* **Join Event:** Displays a custom title and subtitle to the player immediately upon joining the world.
* **Test Command:** Adds the `/title` command to manually test title display.

## 🛠️ Prerequisites

To run or compile this project, you need:

* **Java 25** (Defined in `gradle.properties` and `build.gradle`).
* A valid **Hytale Server** installation (extracted via Launcher or CLI tool).

## ⚙️ Environment Setup

Since this project references game files locally, you must configure your installation path in the `gradle.properties`
file.

1. Open `gradle.properties`.
2. Edit the `hytaleHome` variable to point to your Hytale installation folder.

Example `gradle.properties`:

```properties
group=com.github.nxkoo
name=HytaleProject
version=1.0.0
java_version=25
# Path to Hytale installation (Adjust for your computer)
hytaleHome=D:/Program Files/Hypixel Studios/Hytale/install
# Or: C:/Users/YourUser/AppData/Roaming/Hytale/install
game_build=latest
patchline=release

```

## 🚀 How to Run

### Via IntelliJ IDEA (Recommended)

The project includes Gradle run configurations integrated with IntelliJ.

1. Open the project in IntelliJ.
2. Wait for Gradle indexing to finish.
3. Go to **Run Configurations** and select the `HytaleServer` task.
4. Run it. The server will start with the configured parameters (including `authenticated` mode and loading mods from
   the `src/main` folder).

### Via Terminal

To build the `.jar` file:

```bash
./gradlew build
```

The generated file will be located in `build/libs/`.

## 🎮 Commands

| Command  | Description                                                 | Permission                   |
|----------|-------------------------------------------------------------|------------------------------|
| `/title` | Sends a test title ("hytaleproject.title") to the executor. | None (AbstractPlayerCommand) |

## 📂 Project Structure

* **Main.java**: The mod's entry point. Registers the `/title` command and the `AddPlayerToWorldEvent` listener.
* **build.gradle**: Automation script defining dependencies and the server execution task.

---

**Author:** [Nxkoo](https://github.com/nxkoo)