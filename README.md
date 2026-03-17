# dog_game_java
Java Swing GUI game simulating virtual pet care with state management, event-driven interactions, and multi-threaded animation.


# 🐶 Java Virtual Pet Game

## 1. Project Overview

This project is a Java Swing-based GUI application where users raise a virtual dog by managing its status through various interactive actions.
The goal of the game is to maintain balanced states and avoid game-over conditions while achieving different endings.

---

## 2. Features

* Interactive GUI using Java Swing
* Event-driven user interaction (MouseListener)
* Real-time state management system
* Multiple endings based on user choices
* Multi-threaded animation (walking scene)

---

## 3. Game Mechanics

The dog has four main status indicators:

* Affection
* Cleanliness
* Hunger
* Stress

Each action affects these values, and the player must keep them balanced.

Game Over occurs when:

* Any status falls below 0
* Stress exceeds 100

Different failure conditions lead to different endings.

---

## 4. System Architecture

### Main Components

* `DogGameGUI.java`
  → Initial screen, name input, and main UI setup

* `DogStatusScreen.java`
  → Core game logic and state management

* `PlayWindow.java / CareWindow.java / FeedWindow.java`
  → Action selection and state updates

* `WalkingThread.java`
  → Multi-threaded animation for walking activity

---

## 5. Key Implementation Details

### Event Handling

* Used `MouseListener` for user interactions
* GUI updates dynamically based on user actions

### State Management

* Each activity updates multiple status variables
* Real-time UI updates using `setText()`

### Multi-threading

* Implemented animation using separate threads
* Smooth movement achieved with controlled `sleep()` intervals

---

## 6. Results

* Successfully implemented a fully interactive GUI game
* Demonstrated event-driven programming and state management
* Implemented multi-threading for dynamic animation

---

## 7. Tech Stack

* Java
* Java Swing (GUI)
* Thread (Multi-threading)

---

## 8. What I Learned

* Designing interactive GUI applications using Java Swing
* Handling user events with event-driven programming
* Managing application state and game logic
* Implementing multi-threading for real-time animations
