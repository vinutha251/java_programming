import java.util.Scanner;

public class practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Sentence to type
        String sentence = "";

        System.out.println("Type the following sentence exactly:");
        System.out.println(sentence);
        System.out.println();

        // 2. Start timer
        long startTime = System.currentTimeMillis();

        // 3. User input
        String userInput = sc.nextLine();

        // 4. End timer
        long endTime = System.currentTimeMillis();

        // 5. Calculate time taken in seconds
        double timeTaken = (endTime - startTime) / 1000.0;

        // 6. Count words in input
        String[] words = userInput.trim().split("\\s+");
        int wordCount = words.length;

        // 7. Calculate WPM
        double wpm = (wordCount / timeTaken) * 60;

        // 8. Compare with original sentence
        int correctWords = 0;
        String[] originalWords = sentence.split("\\s+");
        for (int i = 0; i < Math.min(words.length, originalWords.length); i++) {
            if (words[i].equals(originalWords[i])) {
                correctWords++;
            }
        }

        // 9. Show results
        System.out.println("\nTime taken: " + timeTaken + " seconds");
        System.out.println("Total words typed: " + wordCount);
        System.out.println("Correct words: " + correctWords);
        System.out.printf("Typing speed: %.2f WPM\n", wpm);

        sc.close();
    }
}
