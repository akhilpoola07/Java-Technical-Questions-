//leet code 1528
public class leetcode1528 {
    public String restoreString(String s, int[] indices){
        char[] result = new char[s.length()];
        for (int i = 0; i < s.length(); i++) {
            result[indices[i]] = s.charAt(i);
        }
        return new String(result);
    }
public static void main(String[] args) {
    leetcode1528 solution = new leetcode1528();
    String s = "codeleet";
    int[] indices = {4, 5, 6, 7, 0, 2, 1, 3};
    String result = solution.restoreString(s, indices);
    System.out.println(result); // Output: "leetcode"
}