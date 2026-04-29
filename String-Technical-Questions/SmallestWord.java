import java.util.Scanner;
public class SmallestWord {
    
}public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        String str = "Java is a programming language";
        String[] words = str.split(" ");
        String smallestWord = words[0]; // Initialize with the first word

        for (String word : words) {
            if (word.length() < smallestWord.length()) {
                smallestWord = word;
            }
        }

        System.out.println("The smallest word is: " + smallestWord);
    }
