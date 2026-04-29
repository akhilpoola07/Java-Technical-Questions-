//leet code 1859


public class leetcode1859 {
    public String sortSentence(String s){
        String[] words = s.split(" ");
        String[] sorted = new String[words.length];
        for (String word : words) {
            int index = word.charAt(word.length() - 1) - '0' - 1;
            sorted[index] = word.substring(0, word.length() - 1);
        }
        return String.join(" ", sorted);
    }

public static void main(String[] args) {
    leetcode1859 solution = new leetcode1859();
    String s = "is2 sentence4 This1 a3";
    String result = solution.sortSentence(s);
    System.out.println(result); // Output: "This is a sentence"
}
}
