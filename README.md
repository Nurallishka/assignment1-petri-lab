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

Species has no setter because it stays fixed after a microbe is created. Energy changes only through eating, metabolism, and division, which keeps its limits enforced; generation is assigned by `divide()` to preserve parentage. `tick()` saves the original count because only microbes present at the start of that tick should be processed. A daughter would not divide immediately, but it would lose energy to metabolism if it were processed in the same tick. I fixed a test that fed one microbe but checked another one's energy; it now checks the same object.

## 5. AI use

OpenAI Codex was used as a tutor to explain the assignment and help find and fix errors. It also helped draft and review `Microbe`, `PetriDish`, `Main`, `PetriTests`, and the class diagram. I reviewed the suggestions and am preparing to explain and modify the code myself.

## Project layout

- `src/`: Java source files (`Microbe`, `PetriDish`, `Main`, `PetriTests`)
- `docs/classes.png`: UML class diagram
- `docs/classes.puml`: editable PlantUML class diagram source
- `docs/classes.svg`: rendered class diagram
- `screenshots/`: screenshots of the main program and passing tests
