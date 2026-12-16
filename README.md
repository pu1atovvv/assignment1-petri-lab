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
<!-- TODO: rewrite these answers in your own words before submitting -->

**Why is there no setter for species, energy and generation?**
Species is `final`: a microbe cannot turn into another species. Energy must only change through the microbe's own behaviour (`eat()`, `live()`, `divide()`), so the 0–100 rule is always kept and nobody can just set it to 500. Generation is fixed at birth: it is 1 for a new microbe and only `divide()` sets the daughter's generation. A setter would let outside code break these rules.

**Why does `tick()` save `before`, even though a daughter (energy ≤ 50) could not divide in its first tick anyway?**
`add()` increases `count` during the loop. If the loop used `count` directly, the new daughters would also be visited in the same tick: they would call `live()` and lose energy before their first real tick. Saving `before` makes the rule clear and correct: only the microbes that were in the dish at the start of the tick live and divide; daughters start from the next tick.

**One bug I met and how I fixed it:**
TODO: write your own bug here (for example: `averageEnergy()` returned a whole number because `sum / alive` was integer division; I fixed it with `(double) sum / alive`).

## 5. AI use
Tool: Claude (Anthropic).
What for and which parts: TODO: describe honestly what the AI did (for example, explaining Java concepts, writing or checking which classes/methods).
