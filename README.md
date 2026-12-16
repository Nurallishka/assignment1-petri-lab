# Petri Lab - Assignment 1

## 1. What the program does

The program models microbes that consume food, spend energy on metabolism, divide, and die. A Petri dish stores microbes in a fixed-size array and advances them one tick at a time. Each tick applies metabolism first, then attempts division for the microbes that existed at the start of that tick. The dish can report population statistics and remove dead microbes while preserving the order of survivors.

## 2. Compile and run

Requires Java 17 or newer. Verified with `javac --release 17`. From this directory:

```sh
mkdir -p out
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

Screenshots of the program output and test results are included below.

## 3. Test output

`PetriTests` runs normal, boundary, and invalid-input checks and prints a pass/fail summary. The run shown below passed all 27 checks.

### Main program

![Main program output](screenshots/main.png)

### Test results

![PetriTests: 27 passed, 0 failed](screenshots/tests.png)

## 4. Design questions and bug fixed

Species, energy and generation do not have setters because they change only by the program rules. `tick()` saves the old count so new microbes don't act in the same tick. I fixed a test that checked energy from the wrong microbe.

## 5. AI use

I used AI as a tutor to help me understand the assignment and fix errors in my code. The AI helped explain problems and suggest corrections. I reviewed the changes and used them to complete the project.

## Project layout

- `src/`: Java source files (`Microbe`, `PetriDish`, `Main`, `PetriTests`)
- `docs/classes.png`: UML class diagram
- `docs/classes.puml`: editable PlantUML class diagram source
- `docs/classes.svg`: rendered class diagram
- `screenshots/`: screenshots of the main program and passing tests
