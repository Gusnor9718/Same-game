# Same Game

A classic Same Game puzzle written in Java with Swing. Click on groups of two or more tiles of the same color to remove them. The bigger the group, the more points you get. Clear the whole board to win!

## Features

- **Four difficulty levels:** Easy (2 colors), Medium (3), Hard (4) and Expert (5)
- **Scoring system:** a group of *n* tiles gives (n − 1)² points, so it pays off to build up large groups
- **Hint button** that highlights the largest connected group on the board
- **High score** that is saved between game sessions
- **Sound effects** when tiles are removed
- **Console output** of the board (R, B, G, Y, M) for debugging
- **JUnit 5 tests** for the game logic

## Design patterns

The project is built around three design patterns.

### Model–View–Controller (MVC)

The code is split into three clear areas of responsibility:

| Part | Class | Responsibility |
|---|---|---|
| **Model** | `SameGameModel` | The board, rules, scoring, win/loss and high score. Knows nothing about the graphics. |
| **View** | `SameGameView` | Draws the board based on the model's data. |
| **Controller** | `SameGameController` | Builds the window, connects model and view, and handles the buttons. |

Since the model does not depend on Swing, the game logic can be tested on its own, which is what `SameGameTest` does.

### Observer

The model notifies interested objects when something happens in the game, without needing to know who they are. All observers implement the `SameGameObserver` interface:

- `SoundObserver` plays a sound when tiles are removed
- `SameGamePrintObserver` prints the board to the console

Observers are registered with `addObserver()`, and the model calls `notifyObservers()`. To add something new, such as animations or statistics, you just write a new observer. The model does not need to change.

### Strategy

How the player controls the game is interchangeable through the `GameInputStrategy` interface, which has the methods `register()` and `unregister()`:

- `MouseInputStrategy` is the current strategy. A click removes the group under the mouse pointer.

The controller switches strategy with `setInputStrategy()`, which unregisters the old one and registers the new one. This makes it easy to add other ways to control the game, such as keyboard controls (`KeyboardInputStrategy`), without touching the rest of the code.

## Running the game

Requires Java 8 or later.

```bash
javac -cp lib/junit-platform-console-standalone-1.13.0-M3.jar *.java
java SameGameController
```

## Running the tests

```bash
java -jar lib/junit-platform-console-standalone-1.13.0-M3.jar -cp . --scan-classpath
```

## Project structure

```
SameGameModel.java          Model: game logic and rules
SameGameView.java           View: draws the board
SameGameController.java     Controller: window, buttons, main()
SameGameObserver.java       Observer interface
SoundObserver.java          Observer: sound effects
SameGamePrintObserver.java  Observer: console output
GameInputStrategy.java      Strategy interface
MouseInputStrategy.java     Strategy: mouse controls
SameGameHighScore.java      Saves and loads the high score
SameGameTest.java           JUnit tests
*.wav, *.mp3                Sound files
lib/                        JUnit
```

## Authors

- Gustaf ([@Gusnor9718](https://github.com/Gusnor9718))
- joeand21
