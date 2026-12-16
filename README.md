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
Why are there no setters for species, energy, and generation?

Why does tick() save before = count?

One bug and fix?
## 5. AI use
Used Gemini for explanations, checking requirements, and drafting README.md. 