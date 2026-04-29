//leetcode 58. Length of Last Word
//problem statement: https://leetcode.com/problems/length-of-last-word/

public class Leetcode58 {
    public int lengthOfLastWord(String s) {
        s = s.trim();
        
    
}int count = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == ' ') {
                break;
            }
            count++;
        }
        return count;
    }

