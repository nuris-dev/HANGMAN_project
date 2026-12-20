

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;
import java.io.File;

public class HangMAN {

    static Scanner in = new Scanner(System.in);
    static Random random = new Random();

    // 1. Load words from file
    public static ArrayList<String> loadWords() {

        ArrayList<String> words = new ArrayList<>();
        File file = new File("words.txt");

        try {
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String word = reader.nextLine().trim().toLowerCase();

                if (!word.isEmpty()) {
                    words.add(word);
                }
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("File not found!");
        }

        return words;
    }

    // 2. Get random word
    public static String getRandomWord(ArrayList<String> words) {

        int index = random.nextInt(words.size());

        return words.get(index);
    }

    // 3. Create hidden word
    public static StringBuilder createHiddenWord(String word) {

        StringBuilder hiddenWord = new StringBuilder();

        for (int i = 0; i < word.length(); i++) {
            hiddenWord.append("_");
        }

        return hiddenWord;
    }

    // 4. Check if guessed letter exists
    public static boolean checkGuess(String word, char guess) {

        return word.indexOf(guess) != -1;
    }

    // 5. Reveal guessed letters
    public static void revealLetters(String word, StringBuilder hiddenWord, char guess) {

        for (int i = 0; i < word.length(); i++) {

            if (word.charAt(i) == guess) {
                hiddenWord.setCharAt(i, guess);
            }
        }
    }

    // 6. Check if the word is completely guessed
    public static boolean isWordGuessed(StringBuilder hiddenWord) {

        return hiddenWord.indexOf("_") == -1;
    }

    // 7. Check if user input is valid
    public static boolean isValidGuess(String input) {

        if (input.length() != 1) {
            return false;
        }

        if (!Character.isLetter(input.charAt(0))) {
            return false;
        }

        return true;
    }

    // 8. Display current game status
    public static void displayGameStatus(
            StringBuilder hiddenWord,
            int attempts,
            ArrayList<Character> guessedLetters) {

        System.out.println("\nWord: " + hiddenWord);
        System.out.println("Attempts left: " + attempts);
        System.out.println("Guessed letters: " + guessedLetters);
    }

    // 9. Main game logic
    public static void playGame() {

        ArrayList<String> words = loadWords();

        if (words.isEmpty()) {
            System.out.println("No words available!");
            return;
        }

        String secretWord = getRandomWord(words);
        StringBuilder hiddenWord = createHiddenWord(secretWord);

        int attempts = 6;

        ArrayList<Character> guessedLetters = new ArrayList<>();

        System.out.println("\n=== HANGMAN GAME ===");

        while (attempts > 0 && !isWordGuessed(hiddenWord)) {

            displayGameStatus(hiddenWord, attempts, guessedLetters);

            System.out.print("Enter a letter: ");
            String input = in.next().toLowerCase();

            if (!isValidGuess(input)) {
                System.out.println("Please enter one valid letter!");
                continue;
            }

            char guess = input.charAt(0);

            if (guessedLetters.contains(guess)) {
                System.out.println("You already guessed this letter!");
                continue;
            }

            guessedLetters.add(guess);

            if (checkGuess(secretWord, guess)) {

                revealLetters(secretWord, hiddenWord, guess);

                System.out.println("Correct!");

            } else {

                attempts--;

                System.out.println("Wrong!");
            }
        }

        if (isWordGuessed(hiddenWord)) {

            System.out.println("\nCongratulations! You won!");
            System.out.println("The word was: " + secretWord);

        } else {

            System.out.println("\nGame over!");
            System.out.println("The correct word was: " + secretWord);
        }
    }

    // 10. Program entry point
    public static void main(String[] args) {

        boolean playAgain = true;

        while (playAgain) {

            playGame();

            System.out.print("\nDo you want to play again? (yes/no): ");

            String answer = in.next().toLowerCase();

            playAgain = answer.equals("yes");
        }

        System.out.println("\nThank you for playing!");

        in.close();
    }
}
