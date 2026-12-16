# Petri Lab: Grow Your First Colony

## 1. What the program does
The program simulates a small colony of microbes in a Petri dish. Each `Microbe` eats food, burns energy every tick, divides into two when it has enough energy and dies when its energy reaches 0. A `PetriDish` keeps the microbes in a fixed-size array and moves time forward one tick at a time. Every class protects its own data: invalid values (blank names, energy outside 0–100, size outside 0.5–10.0, NaN) are replaced or rejected, so they never get inside an object.

## 2. How to compile and run
Java 17 or newer.
```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots
Main output:

![Main output](docs/screenshots/main.png)

All tests passing:

![Tests](docs/screenshots/tests.png)

Class diagram: [docs/classes.png](docs/classes.png)

## 4. Questions

**Why is there no setter for species, energy and generation?**
Species is final: a microbe cannot change into another species. Energy must change only through eat(), live() and divide(), so it always stays between 0 and 100. Generation is set when the microbe is born and only divide() gives the daughter a new generation. A setter would let other code break these rules.

**Why does tick() save before?**
add() makes count bigger while the loop is running. If the loop used count, the new daughters would also live() in the same tick and lose energy too early. Saving before means only the old microbes live and divide in this tick; daughters start from the next tick.

**One bug I met and how I fixed it:**
I opened Main.java directly from inside the zip file. IntelliJ opened it in Safe mode and there was no Run button. I fixed it by extracting the zip and opening the extracted folder as a project.

## 5. AI use
Tool: Claude (Anthropic).
I used Claude to help me write the code for all four classes (Microbe, PetriDish, Main, PetriTests), the class diagram and the README. I ran the program and the tests in IntelliJ, fixed the project setup, made the screenshots and uploaded everything to GitHub step by step. I am now going through the code line by line so I can explain and change it myself at the defense. My prompts are saved and I can show them.





