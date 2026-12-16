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

The captured console outputs are in `screenshots/main-output.txt` and `screenshots/tests-output.txt`. They are text captures rather than image screenshots.

## 3. Test output

`PetriTests` runs normal, boundary, and invalid-input checks and prints a pass/fail summary. See `screenshots/tests-output.txt`.

## 4. Design questions and bug fixed

There is no species setter because species is fixed at construction, keeping the microbe's identity consistent. Energy has no setter because it changes only through feeding, metabolism, and division, so its bounds and life rules stay together. Generation has no setter because it is derived from parentage during division and should not be arbitrarily changed.

`tick()` stores the original count before processing. Newly created daughters are appended to the dish but do not live or divide until the next tick. This prevents a daughter from acting in the same tick in which it is created and keeps the tick's population boundary clear. A division attempted when the dish is full still splits the parent, as required by the specified `divide()` behavior; the daughter is discarded because there is no free slot.

A bug caught while implementing the tests was accidentally relying on one `Microbe` object for feeding and another for checking its energy. The test now checks the same instance, so it verifies the energy cap correctly.

## 5. AI use

OpenAI Codex was used to draft and review the Java classes, test cases, UML source, and README. The generated code was edited and compiled as part of this work. No prompts were saved separately.

## Project layout

- `src/`: Java source files (`Microbe`, `PetriDish`, `Main`, `PetriTests`)
- `docs/classes.png`: UML class diagram
- `docs/classes.puml`: editable PlantUML class diagram source
- `docs/classes.svg`: rendered class diagram
- `screenshots/`: captured console output for the main program and tests
