// leetcode 1961- check if S is formed by concatenating a substring of itself
// problem statement: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
public class leetcode1961 {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
       String temp="";
        for (String word : words) {
            temp += word;
            if (temp.equals(s)) {
                return true;
            }
        return false;
    }
}
}