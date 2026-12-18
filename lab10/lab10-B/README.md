# Lab 10 – Part 2: Draggable Circles

A JavaFX window that starts empty (white). Every time the mouse enters the window, a circle with a random position, radius, and color is added. Each circle can be moved by dragging it with the mouse, and all circles can be moved together using the arrow keys.

## Features

- Mouse enters the window: a random circle is added
- Drag a circle with the mouse to move it
- Arrow keys (UP, DOWN, LEFT, RIGHT) move all circles

## Concepts covered

- Mouse events: `setOnMouseEntered`, `setOnMouseDragged`
- Keyboard events: `setOnKeyPressed`
- Lambda expressions
- `Pane` layout and `Circle` shapes

![Screenshot](screenshot.png)

## Run

Requires Java and the JavaFX SDK:

```bash
javac --module-path /path/to/javafx/lib --add-modules javafx.controls Main.java
java  --module-path /path/to/javafx/lib --add-modules javafx.controls Main
```
