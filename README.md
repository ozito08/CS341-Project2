# Game World

CS341 final project. A Java Swing canvas animates four objects using the supplied PNG sprites.

## Build and run

Install JDK 17 or later and Maven 3.9 or later. From this directory, run:

```sh
mvn verify
java -jar target/game-world-1.0.0.jar
```

The JAR includes the images. To run only the JUnit suite, use `mvn test`.

## Controls and movement

Type A starts selected. Press Tab to advance the blue outline through A, B, C, and D, then back to A. Hold an allowed arrow key to move the outlined sprite. Release the arrow key to stop it. The outlined sprite waits for input while the other sprites follow their default behavior.

| Sprite | Allowed arrows | While deselected |
| --- | --- | --- |
| Type A | Up, Down | Bounces vertically |
| Type B | Up, Down, Left, Right | Patrols right, down, left, then up, turning at canvas boundaries |
| Type C | Left, Right | Bounces horizontally |
| Type D | Up, Down, Left, Right | Stays where the player left it |

Sprites retain the facing of their most recent move and may pass each other. The canvas confines movement using the dimensions of the currently displayed image. A, B, and C resume their current patrol leg when deselected.

## Architecture

The model owns selection, movement, patrols, and sprite state. The Swing view draws snapshots of that state. The controller handles keyboard input and the animation timer. The application entry point wires these parts together. The model gets image dimensions through the `SpriteMetrics` interface, so it has no Swing dependency.

## Submission materials

- [Design-pattern justification](submission/design-pattern.md)
- [Use-case scenarios](submission/use-cases.md)
- [UML class diagram](submission/uml-class-diagram.svg)
