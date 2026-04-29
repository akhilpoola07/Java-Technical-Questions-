public class LargestWord1 {
    public static void main(String[] args) {
        String str = "Java is a programming language";
        String[] words = str.split(" ");
        String largestWord = "";

        for (String word : words) {
            if (word.length() > largestWord.length()) {
                largestWord = word;
            }
        }

        System.out.println("The largest word is: " + largestWord);
    }'   
    0
    '
}
