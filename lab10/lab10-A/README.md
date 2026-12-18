# Lab 10 – Part 1: Event Handling Techniques

A JavaFX window with a text field and four buttons. Clicking a button writes a different message in the text field, and each button handles its click event using a different technique.

## Features

| Button | Message | Handler technique |
|--------|---------|-------------------|
| Ev1 | Hello1 | Outer class implementing `EventHandler` |
| Ev2 | Hello2 | Inner class implementing `EventHandler` |
| Ev3 | Hello3 | Anonymous inner class |
| Ev4 | Hello4 | Lambda expression |

## Concepts covered

- Events and handlers: `EventHandler<ActionEvent>`, `setOnAction`
- Outer, inner, and anonymous classes
- Lambda expressions
- Layouts: `VBox` and `HBox`
- Controls: `TextField` and `Button`

![Screenshot](Screenshot.png)

## Run

Requires Java and the JavaFX SDK:

```bash
javac --module-path /path/to/javafx/lib --add-modules javafx.controls Lab10.java
java  --module-path /path/to/javafx/lib --add-modules javafx.controls Lab10
```
