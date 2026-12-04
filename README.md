# Terminal Quest

**Terminal Quest** is a turn-based dungeon adventure played entirely in the terminal, written in Java 17 and built with Apache Maven.

Explore dangerous rooms, fight monsters, collect gold, manage healing potions, and defeat the Ancient Dragon to win.

The project demonstrates practical Java development with automated builds, testing, static analysis, structured logging, and continuous integration.

## Features

- Turn-based combat with randomly generated encounters.
- Five-room progression ending in a boss battle.
- Health, healing potions, gold rewards, and victory conditions.
- Save and load progress using JSON.
- Informative diagnostic logging.
- Automated JUnit tests, Checkstyle and Git pre-commit checks.
- Executable JAR packaging with Maven.

## Requirements

- Java Development Kit (JDK) 17 or newer.
- Apache Maven 3.9 or newer.
- Git for cloning and contributing.
- Internet access for the initial dependency download.

Maven automatically resolves external dependencies from Maven Central.

## Quick start

Clone the repository:

    git clone https://github.com/muhammad-abdallah/terminal-quest.git
    cd terminal-quest

Build and verify the project:

    mvn -B clean verify

Launch the game:

    java -jar target/terminal-quest-1.0.0.jar

Display the application version:

    java -jar target/terminal-quest-1.0.0.jar --version

The packaged JAR contains the application's required runtime libraries.

## Beginner tutorial

Follow the [step-by-step tutorial](docs/tutorials/tutorial.md) to build Terminal Quest, play your first adventure, and save and restore progress.

## Gameplay

To win, clear four regular rooms and defeat the Ancient Dragon in the fifth room.

| Command | Description |
| --- | --- |
| `help` or `?` | Display available commands |
| `explore` | Enter a new room and encounter an enemy |
| `attack` | Attack the current enemy |
| `heal` | Use a potion to recover up to 20 HP |
| `status` | Display health, potions, gold, rooms, and enemy |
| `save` | Save the current adventure |
| `load` | Restore a previously saved adventure |
| `new` | Start a new adventure |
| `version` | Display the current application version |
| `quit` or `exit` | Exit the application |

A defeated enemy awards gold. Clearing certain rooms also rewards a healing potion.

Remember to save before quitting if you want to preserve your progress.

## Saving and configuration

The default save location is:

    ~/.terminal-quest/save.json

Override it using the `TERMINAL_QUEST_SAVE` environment variable:

    TERMINAL_QUEST_SAVE=./save.json java -jar target/terminal-quest-1.0.0.jar

Save files use JSON serialization through Jackson Databind. The application validates loaded game data and rejects malformed or invalid saves.

## Building and testing

The Maven project configuration is in [pom.xml](pom.xml).

Main dependencies:

- **Jackson Databind:** JSON serialization and deserialization.
- **SLF4J and Logback:** Application logging.
- **JUnit Jupiter:** Unit testing.

Compile and package:

    mvn -B clean package

Run the unit tests:

    mvn -B clean test

Run the full build, including Checkstyle:

    mvn -B clean verify

Run the integration smoke test:

    bash scripts/smoke-test.sh

The project contains ten deterministic JUnit tests in:

- [GameEngineTest.java](src/test/java/fr/emse/terminalquest/GameEngineTest.java)
- [GameRulesTest.java](src/test/java/fr/emse/terminalquest/GameRulesTest.java)

These cover exploration, combat restrictions, enemy rewards, boss victory, defeat, healing limits, progress resets, JSON persistence, and invalid save handling.

The GitHub Actions workflow is defined in [.github/workflows/build.yml](.github/workflows/build.yml).

## Static code analysis

Terminal Quest uses Apache Maven Checkstyle Plugin 3.6.0.

Configuration: [config/checkstyle.xml](config/checkstyle.xml).

Run the analysis with:

    mvn -B checkstyle:check

No separate installation is required; Maven downloads the plugin.

The rules check import hygiene, mandatory braces, empty statements, empty catch blocks, equals/hashCode consistency, tabs, and line length.

Violations cause the analysis to fail, identifying the affected file and rule.

The initial analysis identified 15 violations, which were corrected. The verified build reports zero Checkstyle violations.

### Automatic pre-commit checks

A version-controlled Git hook runs Checkstyle before each commit.

Hook: [.githooks/pre-commit](.githooks/pre-commit).

Activate it once after cloning:

    git config --local core.hooksPath .githooks

The hook requires JDK 17+ and Maven 3.9+.

A test with an intentional tab-character violation confirmed that the hook rejects invalid commits. Valid commits pass after Checkstyle succeeds.

## Application logging

Terminal Quest uses SLF4J and Logback.

Configuration: [src/main/resources/logback.xml](src/main/resources/logback.xml).

The main logging implementation is in [GameEngine.java](src/main/java/fr/emse/terminalquest/GameEngine.java).

| Level | Example |
| --- | --- |
| TRACE | Combat damage and remaining enemy health |
| DEBUG | Generated encounters and enemy details |
| INFO | New adventures, victories, successful saves and loads |
| WARN | Unknown commands |
| ERROR | Save and load failures, including exceptions |

The default logging level is INFO.

Enable detailed logging with:

    TQ_LOG_LEVEL=TRACE java -jar target/terminal-quest-1.0.0.jar

Logs are written to standard error, keeping them separate from normal game output.

## Project structure

    pom.xml
    LICENSE
    README.md
    CONTRIBUTING.md
    config/checkstyle.xml
    .githooks/pre-commit
    .github/workflows/build.yml
    scripts/smoke-test.sh
    src/main/java/fr/emse/terminalquest/
        Main.java
        GameEngine.java
        GameState.java
        Monster.java
        EncounterFactory.java
        SaveRepository.java
        VersionInfo.java
    src/main/resources/
        game.properties
        logback.xml
    src/test/java/fr/emse/terminalquest/
        GameEngineTest.java
        GameRulesTest.java

The application separates terminal input/output, game logic, domain models, and JSON persistence so that the rules can be tested independently.

The Maven project version is embedded in the application through the filtered `game.properties` resource.

## Contributing

Contributions and bug reports are welcome.

Before submitting changes:

1. Read [CONTRIBUTING.md](CONTRIBUTING.md).
2. Activate the Git pre-commit hook.
3. Run `mvn -B clean verify`.
4. Write descriptive commit messages.

## License

Terminal Quest is distributed under the **MIT License**.

See [LICENSE](LICENSE) for the complete terms.

Copyright (c) 2026 Muhammad Abdallah.

## API reference documentation

Terminal Quest uses Javadoc to document its Java API.
The source code includes documentation for gameplay, encounters,
and persistence, including parameters, return values, and exceptions.

Generate the HTML reference with:

    mvn -B javadoc:javadoc

The generated documentation is available at:

    target/reports/apidocs/index.html

Open this file in a browser to explore the API documentation.

The Maven Javadoc Plugin is configured in pom.xml.
Javadoc is generated locally and does not need to be committed.
