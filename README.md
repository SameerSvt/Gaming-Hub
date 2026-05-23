# 📱 Gaming Hub

A modern, highly interactive native Android application that serves as a central dashboard for classic puzzle and logic games. Built from scratch inside **Android Studio** using **Java**, the app showcases clean state architecture, responsive custom layouts, and automated algorithmic problem-solving.

### 🎬 Application Walkthrough
<p align="left">
  <a href="https://github.com/user-attachments/assets/1402e72c-d7d1-475b-b922-ccbd3f404f0e">
    <img src="https://img.shields.io/badge/🎬_View-App_Demo_Video-00C853?style=for-the-badge&logo=youtube&logoColor=white" alt="App Demo" />
  </a>
</p>

---

## 🎮 Core Games & Technical Implementation

### 🔢 Sudoku Solver
* **The Core:** An automated grid-solving engine capable of processing incomplete boards and finding valid solutions instantly.
* **Algorithm Focus:** Utilizes an efficient matrix-backtracking search algorithm to validate rows, columns, and $3 \times 3$ sub-grids sequentially.
* **UI Design:** Replicates a full $9 \times 9$ matrix grid using a responsive field layout coupled with an optimized, integrated numeric input pad for seamless user data entry.

### ❌ Tic-Tac-Toe
* **Gameplay Framework:** Includes a local, fluid turn-based match engine.
* **Layout Design:** Features an interactive, colorful $3 \times 3$ visual matrix. It automatically scales winner alignment markers and displays polished, custom structural popups for `"YOU WON"` or `"YOU LOSE"` game states.

### ✊ Rock Paper Scissors
* **System Logic:** A choice-driven game engine that randomizes and evaluates computer moves against user actions.
* **Dynamic State Tracking:** Features an integrated score-tracking system (`BOT Vs YOU`) that increments based on live game outcomes and includes a quick one-tap canvas reset.

### ❓ Guess the Number
* **Logic Flow:** Generates a randomized bound range where the application prompts logical hints based on user input (tracking dynamic relative parameters like high/low boundaries).

---

## 🎨 User Interface & Architectural Highlights

* **Navigation Drawer Layout:** Features a modern, left-sliding `NavigationView` displaying your app logo, active project credits, and quick dashboard paths (**Home**, **About Us**, **Feedback Form**).
* **Responsive Material Design:** Implements rounded component styling, customized vector drawables, gradient button fields, and custom star-rating bars.
* **Orientation Support:** Formatted and engineered to handle dynamic layout bounds, keeping game states completely intact when rotating canvases (such as the custom landscape layout used in Tic-Tac-Toe).

---

## 🛠️ Tech Stack & Tools

* **Language:** Java
* **IDE:** Android Studio
* **Frontend Layouts:** XML (ConstraintLayout, LinearLayout, CardView, Custom Shapes)
