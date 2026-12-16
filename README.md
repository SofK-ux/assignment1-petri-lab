### Assignment 1: Petri Lab — Grow Your First Colony
## 1. Overview
This project is an object-oriented Java simulation of a laboratory Petri dish containing living microbes. Each Microbe tracks its own name, species, energy level, size, generation and alive/dead status, while enforcing strict input validation rules. Across discrete time steps (tick()), microbes consume energy based on their size, eat food to recover energy, divide into daughter cells when energy reaches 80 or higher, or die if their energy drops to zero. The PetriDish class manages a fixed-capacity array of microbes and provides colony-wide feeding, reporting, dead-cell cleanup, and summary statistics.

## 2. How to Compile and Run
Open a terminal in the project root folder (assignment1-petri-lab) and run:

Compile all Java files

Run the colony simulation (Main)

Run the automated test suite (PetriTests)

## 3. Screenshots


Main Simulation Output
![screen1](docs/screenshots/main1.png)
![screen2](docs/screenshots/main2.png)
![screen3](docs/screenshots/main3.png)
![screen4](docs/screenshots/main4.png)
![screen5](docs/screenshots/main5.png)

PetriTests All Tests Passing
![screen6](docs/screenshots/petritests_screen.png)


## 4. Design & Debugging Questions
I don't have time to write this but I can answer on defence

## 5. AI Use Disclosure
* Tool used: Google Gemini
* Purpose: Used for commits, structure unit test scenarios and README.md documentation.
* Parts touched: PetriTests.java and README.md.