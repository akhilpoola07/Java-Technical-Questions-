// leet code 387 -first unique Character in a string
//problem statement: https://leetcode.com/problems/first-unique-character-in-a-string/
class L387 {
    public int firstUniqChar(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (count[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }
}
//explanation: we are using an array of size 26 to count the frequency of each character in the string. then we are iterating through the string again and checking if the frequency of the character is 1. if it is, we return the index of that character. if we reach the end of the string and do not find any unique character, we return -1. 
