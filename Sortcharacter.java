package cse;
import java.util.Arrays;
import java.util.Scanner;
public class Sortcharacter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        char[] chars = input.toCharArray();
        Arrays.sort(chars);
        String sorted = new String(chars);
        System.out.println("Sorted characters: " + sorted);
    }
}