import java.util.*;

public class Main {
    // Array of words for the game
    static String[] words = {"apple", "banana", "computer", "java", "university", "programming", "scramble"};

    // Scramble function
    public static String scrambleWord(String word) {
        List<Character> letters = new ArrayList<>();
        for (char c : word.toCharArray()) {
            letters.add(c);
        }
        Collections.shuffle(letters);
        StringBuilder scrambled = new StringBuilder();
        for (char c : letters) {
            scrambled.append(c);
        }
        return scrambled.toString();
    }

    // Game logic
    public static void playGame() {
        try (Scanner scanner = new Scanner(System.in)) {
            Random random = new Random();
            int score = 0;
            
            System.out.println("Welcome to Word Scramble!");
            System.out.println("Guess the word from the scrambled letters.\n");
            
            for (int i = 0; i < 5; i++) { // 5 rounds
                String word = words[random.nextInt(words.length)];
                String scrambled = scrambleWord(word);
                
                System.out.println("Scrambled word: " + scrambled);
                System.out.print("Your guess: ");
                String guess = scanner.nextLine();
                
                if (guess.equalsIgnoreCase(word)) {
                    System.out.println("Correct! ✅\n");
                    score++;
                } else {
                    System.out.println("Wrong ❌. The word was: " + word + "\n");
                }
            }
            
            System.out.println("Game Over! Your score: " + score + "/5");
        }
    }

    // Menu
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- WORD SCRAMBLE GAME ---");
            System.out.println("1. Play Game");
            System.out.println("2. Instructions");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> playGame();
                case 2 -> {
                    System.out.println("\nInstructions:");
                    System.out.println("A scrambled word will be shown.");
                    System.out.println("Type your guess. You score a point if correct.\n");
                }
                case 3 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
