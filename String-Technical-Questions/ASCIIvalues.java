//find the ASCII values of the characters in a string and print them
public class ASCIIvalues {
    public static void main(String[] args) {
        String str = "Hello";
        for (char ch : str.toCharArray()) {
            System.out.println("ASCII value of '" + ch + "' is: " + (int) ch);
        }
    }
}
