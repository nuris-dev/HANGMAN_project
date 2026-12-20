# Hangman Game

## 1. Project Overview

**Hangman Game** is a console-based word guessing game developed in Java.

The main goal of the project is to create an interactive game where the player must guess a randomly selected hidden word by entering letters one at a time.

The program selects a random word from an external text file (`words.txt`). The player starts with six attempts and must guess the complete word before running out of attempts.

The project demonstrates the use of Java methods, strings, StringBuilder, ArrayList, loops, conditional statements, file handling, and random number generation.

## 2. Project Objectives

The main objectives of this project are:

- Develop a functional Hangman game using Java.
- Practice modular programming by dividing the program into separate methods.
- Read words from an external text file.
- Use random selection to choose a secret word.
- Implement input validation and repeated-letter detection.
- Apply loops and conditional statements to control the game.
- Work with String, StringBuilder, and ArrayList.

## 3. Technologies Used

The project was developed using:

- **Java** — main programming language.
- **IntelliJ IDEA** — development environment.
- **Scanner** — reading user input and file contents.
- **ArrayList** — storing available words and guessed letters.
- **StringBuilder** — creating and modifying the hidden word.
- **Random** — selecting a random word.
- **File** — accessing the external words file.

## 4. Project Structure

The project contains the following main files:

 Project Structure
![Project Structure](screenshots/sTRUCTURE.png)


**HangMAN.java**

Contains the complete game implementation, including all methods and the main program entry point.

**words.txt**

An external text file containing the words used in the game:

- computer
- programming
- keyboard
- developer
- school
- internet
- java
- monitor

**README.md**

Contains project documentation, explanations, and screenshots.

## 5. Game Features

The game includes the following features:

1. **Random Word Selection** — selects a random word from `words.txt`.
2. **Hidden Word Generation** — replaces the visible representation of the secret word with underscores.
3. **Letter Guessing** — allows the player to enter one letter at a time.
4. **Input Validation** — checks that the player enters exactly one alphabetic character.
5. **Repeated Letter Detection** — prevents the player from guessing the same letter multiple times.
6. **Correct Letter Detection** — checks whether the entered letter exists in the secret word.
7. **Automatic Letter Revealing** — reveals all occurrences of a correctly guessed letter.
8. **Attempt Management** — gives the player six attempts and decreases the number after an incorrect guess.
9. **Game Status Display** — displays the hidden word, remaining attempts, and previously guessed letters.
10. **Win and Lose Conditions** — determines whether the player wins or runs out of attempts.
11. **Play Again Option** — allows the player to start another game without restarting the program.

## 6. Methods and Code Organization

The program is organized into separate methods. Each method performs a specific task, making the code easier to understand, maintain, and test.

### 1. loadWords()

Reads words from the external `words.txt` file and stores them in an ArrayList.

It also removes unnecessary spaces, converts words to lowercase, and skips empty lines.

### 2. getRandomWord()

Receives the list of available words and uses the Random class to select one word randomly.

### 3. createHiddenWord()

Creates a new StringBuilder containing underscores. The number of underscores corresponds to the length of the secret word.

### 4. checkGuess()

Checks whether the letter entered by the player exists in the secret word.

It uses the `indexOf()` method and returns a boolean value.

### 5. revealLetters()

Reveals correctly guessed letters by replacing underscores in the hidden word using `setCharAt()`.

### 6. isWordGuessed()

Checks whether the hidden word still contains underscores. If no underscores remain, the player has guessed the complete word.

### 7. isValidGuess()

Validates player input. It checks that the input contains exactly one character and that the character is a letter.

### 8. displayGameStatus()

Displays the current game status, including the hidden word, remaining attempts, and guessed letters.

### 9. playGame()

Contains the main game logic. It combines the other methods, manages attempts, processes player input, checks guesses, and determines the game result.

### 10. main()

Serves as the program entry point. It starts the game and manages the option to play again.

## 7. Algorithms and Data Structures

The project uses several basic algorithms and data structures.

### Random Word Selection

The program uses:
```java
int index = random.nextInt(words.size());
```

This generates a random index within the available list of words. The selected word is retrieved using `words.get(index)`.

### Hidden Word Generation

A loop runs through the length of the secret word and appends an underscore for each character.

For example:

```text
Secret word: computer
Hidden word: ________
```

### Letter Searching

The `indexOf()` method searches for a guessed character in the secret word.

If the character exists, its index is returned. Otherwise, the method returns `-1`.

### Letter Revealing

The program uses a loop to examine every character of the secret word. When a character matches the player's guess, `setCharAt()` reveals it in the hidden word.

### Attempt Management

The player starts with six attempts.

The number of attempts decreases only when the player enters a new incorrect letter.

### Data Structures

- **ArrayList<String>** — stores the available words.
- **ArrayList<Character>** — stores previously guessed letters.
- **String** — stores the secret word and player input.
- **StringBuilder** — stores the hidden word and allows individual characters to be modified.

## 8. Input Validation and Error Handling

The program includes basic input validation and error handling.

- Rejects inputs containing more than one character.
- Rejects numbers and special characters.
- Prevents repeated guesses.
- Handles an empty word list.
- Displays an error message if the words file cannot be accessed.

Invalid inputs and repeated letters do not decrease the player's attempts.

## 9. Project Challenges

During development, several programming concepts required attention:

- Understanding how to read data from an external text file.
- Working with ArrayList and accessing its elements.
- Understanding the difference between String and StringBuilder.
- Using `indexOf()` to search for characters.
- Using `setCharAt()` to reveal guessed letters.
- Managing attempts and repeated guesses.
- Combining multiple methods into one complete game.

These challenges helped improve my understanding of Java programming and modular code organization.

## 10. Possible Improvements

The project can be improved in the future by adding:

- A graphical user interface (GUI).
- Different difficulty levels.
- A visual Hangman drawing.
- A larger word database.
- A scoring system.
- Categories for different types of words.
- More advanced statistics and game history.

## 11. Test Cases

The project should be evaluated using different test cases to verify that the game works correctly.

The tests should cover:

- Correct letter input.
- Incorrect letter input.
- Repeated letters.
- Invalid characters.
- Multiple-character input.
- Winning the game.
- Losing the game.
- Empty word file.
- Missing word file.
- Starting another game.

**Test input and expected output files:**

```text
tests/
├── input/
│   ├── test01.txt
│   ├── test02.txt
│   └── ...
│
└── output/
    ├── test01.txt
    ├── test02.txt
    └── ...
```

*Note: The test files should be added separately as part of the project testing requirements.*

## 12. Screenshots

The following screenshots demonstrate the project and its functionality.

## 12. Screenshots

### Screenshot 1 — Project Structure
![Project Structure](screenshots/Structure.png)

### Screenshot 2 — Game Start
![Game Start](screenshots/start.png)

### Screenshot 3 — Correct Guess
![Correct Guess](screenshots/correct%20answer.png)

### Screenshot 4 — Incorrect Guess
![Incorrect Guess](screenshots/incorrect%20answer.png)

### Screenshot 5 — Repeated Letter Validation
![Repeated Letter](screenshots/2%20time%20guessed%20.png)

### Screenshot 6 — Winning Result
![Winning Result](screenshots/won%20game.png)

### Screenshot 7 — Losing Result
![Losing Result](screenshots/game%20lose.png)

### Screenshot 8 — Play Again
![Play Again](screenshots/play%20again.png)
## 13. Presentation and Video

**Presentation:**https://docs.google.com/presentation/d/15Yp4vaM14fKVSAK1qD1ygey6ZzprHhTu/edit?usp=sharing&ouid=108575586954758576361&rtpof=true&sd=true

**Video Demonstration:** https://drive.google.com/file/d/1OEYcUUbJfKR6Iq6C7bd65uUv5aK3D6cA/view?usp=sharing

The video presentation will demonstrate:

- Project introduction and objectives.
- Project structure.
- Explanation of the Java methods.
- Important algorithms and data structures.
- Live gameplay demonstration.
- Test cases and their results.
- Challenges and possible improvements.

## 14. Conclusion

The Hangman Game project demonstrates the practical application of fundamental Java programming concepts.

By developing this project, I practiced working with methods, loops, conditions, strings, StringBuilder, ArrayList, file handling, and random number generation.

The project helped me understand how separate methods can work together to create a complete interactive application.
![Play Again](screenshots/attention.png)

---

**Project:** Hangman Game  
**Programming Language:** Java  
**Development Environment:** IntelliJ IDEA  
**Author:** Adylov Nurislam