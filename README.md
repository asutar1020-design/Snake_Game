# Snake Game (Enhanced Version)

This project is an enhanced and modified version of the original **Snake Game** created by **Hexadeciman**.

The original project was built using Java Swing and Threads.

This version includes gameplay and UI improvements while keeping the core structure intact.

---

## 🔥 What's New in This Version

- Slower and smoother default snake speed
- Speed control using `+` and `-` keys
- Improved modern UI colors (dark theme)
- Rounded grid cells
- Reliable keyboard handling using Swing Key Bindings
- Cleaner redraw logic (no flickering)

---

## 🎮 How It Works

The game uses:

- Java Swing for UI
- A separate Thread for the game loop
- 20x20 grid layout
- Dynamic snake body tracking using ArrayList
- Collision detection (self-bite + food)

---

## ▶ How to Run

### Requirements:
- Java installed (JDK 8+ recommended)

### Run from Source:
```bash
javac *.java
java Main