package cse;
import java.util.Scanner;
public class SmallestLargestWord {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String input = scanner.nextLine();
        String[] words = input.split("\\s+");
        String smallest = words[0];
        String largest = words[0];
        for (String word : words) {
            if (word.length() < smallest.length()) {
                smallest = word;
            }
            if (word.length() > largest.length()) {
                largest = word;
            }
        }
        System.out.println("Smallest word: " + smallest);
        System.out.println("Largest word: " + largest);
    }
}
/*Enter a sentence: sravani is a girl
Smallest word: a
Largest word: sravani
*/
