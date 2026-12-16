# Petri Lab: Grow Your First Colony

## 1. Description
This Java program simulates a bacterial colony growing inside a Petri dish over discrete time ticks. Each microbe has a name, species, energy level, size, generation and alive status and can eat, consume energy through metabolism, divide or die. The Petri dish stores microbes in a fixed-size array and updates the population step by step

## 2. How to Compile and Run
From the repository root directory:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
``` 

## 3. Screenshots
Main output: docs/screenshots/main.png
PetriTests output: docs/screenshots/tests.png

## 4. Questions
### Why are there no setters for species, energy, and generation?
species does not change after creation, while energy and generation must only update through eat(), live(), and divide() so limits and rules are not broken.
### Why does tick() save before = count?
It fixes the number of existing microbes at the start of the tick so newly added daughters are not processed in the same tick.
### One bug and fix?
Adding energy + food directly could overflow int on huge numbers. fixed by checking against 100 - energy first so energy caps safely at 100
## 5. AI use
Used Gemini for explanations, checking requirements, and drafting README.md. 
