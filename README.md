# Petri Lab: Grow Your First Colony
## What the program does?
   This project simulates a Petri dish containing different microbes. Each microbe has a name, species, energy, size, and generation. Microbes can eat, lose energy, divide, and die. The PetriDish class stores microbes in an array and manages the simulation through ticks.

## Project Structure
• `Microbe.java` — represents an individual microbe.

• `PetriDish.java` — manages the microbes in the dish.
   
• `Main.java` — runs the simulation.
   
• `PetriTests.java` — checks the program’s functionality.

• `docs/classes.png` — UML class diagram.

## How to Compile and Run
   Open the terminal in the project folder.

Compile:

`javac -d out src/*.java`

Run the main program:

`java -cp out Main`

Run the tests:

`java -cp out PetriTests`

## Screenshots of the `main` output and of all tests passing
<img width="2880" height="1920" alt="Снимок экрана 2026-12-16 152323" src="https://github.com/user-attachments/assets/24b740e4-f797-476c-a926-8ebd9463fd2e" />

<img width="2880" height="1920" alt="Снимок экрана 2026-12-16 152336" src="https://github.com/user-attachments/assets/890b154a-5ff2-4e96-852a-c1f082886d60" />

<img width="2880" height="1920" alt="Снимок экрана 2026-12-16 160010" src="https://github.com/user-attachments/assets/c52d526d-f029-4dae-bd6b-558ceb63bd69" />

## Questions
### Why is there no setter for species, energy, and generation?

There are no setters because these fields should not be changed freely from outside the class. Species and generation are fixed when a microbe is created. Energy changes only through methods such as feeding, dividing, and using energy. This protects the program from invalid values and keeps the data consistent.

### Why does tick() save the original count before division?

The original count is saved because new daughter microbes should not act during the same tick in which they are created. Only microbes that were already in the dish at the beginning of the tick should live and divide. New microbes start participating from the next tick.

### One bug I encountered and how I fixed it:
   One problem I encountered was adding a microbe to a full dish. I fixed it by checking whether the array was full before adding a new microbe. If there is no free space, the add() method returns false. This prevents the program from trying to insert a microbe outside the array

### AI Use
   ChatGPT was used to help explain Java syntax, understand the assignment requirements, to correct answers gramatically and clarify programming concepts. I wrote and tested the project code myself.
