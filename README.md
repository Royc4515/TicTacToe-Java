<div align="center">

# 🎮 TicTacToe

**A Robust, Object-Oriented Java Implementation**

[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Build Tool](https://img.shields.io/badge/Ant-Build-A81C7D?style=for-the-badge&logo=apacheant&logoColor=white)](https://ant.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)](LICENSE)

</div>

---

## 📖 Overview
A premium console-based TicTacToe game supporting dynamic board sizes and smart automated opponents. Designed with clean architecture and extensibility in mind.

## ✨ Features
- **🧩 Flexible Board Size**: Supports any grid size from **3x3** up to **10x10**.
- **🤖 Intelligent AI**: Challenge an automated bot that plays randomly but legally.
- **⚔️ Multiple Modes**:
  - 👤 vs 👤 **Human vs Human**
  - 👤 vs 🤖 **Human vs Auto**
  - 🤖 vs 🤖 **Auto vs Auto (Simulation)**
- **🏆 Score Tracking**: Persistent win counting for the session.

## 🛠️ Technical Highlights
This project serves as a showcase of solid software engineering principles:

### 📐 Object-Oriented Design
- **Polymorphism**: Seamlessly handles `Player` and `AutoPlayer` through inheritance.
- **Encapsulation**: Strict control over `Board` state and game logic.
- **SRP Compliant**: Separation of concerns between `Game` Control, `Board` Logic, and `Player` Interaction.

### 🚀 Algorithmic Efficiency
- **Scalable Logic**: The win-checking algorithm operates dynamically on `N x N` grids, checking rows, columns, and diagonals in optimized time.

### 🛡️ Robust Engineering
- **Input Validation**: foolproof input handling ensures the game never crashes on invalid user data.

---

## 🚀 Getting Started

### Prerequisites
- **Java JDK** (8 or higher)
- **Apache Ant**

### 📦 Build & Run
1. **Compile**:
   ```bash
   ant compile
   ```
2. **Package**:
   ```bash
   ant jar
   ```
3. **Play**:
   ```bash
   java -jar build/dist/MyJavaProject.jar
   ```

## 🎮 Game Preview
```text
Player PLAYER-X, please enter your move.
+---+---+---+
| X |   | O |
+---+---+---+
|   | X |   |
+---+---+---+
| O |   |   |
+---+---+---+
```

## 👨‍💻 Author
**Roy Carmelli**  
*ID: not gonna give it to you ;)*
