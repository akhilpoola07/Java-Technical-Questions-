// leetcode 125- valid palindrome
//problem statement: https://leetcode.com/problems/valid-palindrome/
public class Solution {
    public boolean isPalindrome(String s) {
        s=s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left =0, right = s.length()-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }   
        return true;
    }
}
//explanation: we are using two pointer approach to check if the string is palindrome or not. we are ignoring all the non-alphanumeric characters and converting the string to lower case. then we are comparing the characters at left and right pointers. if they are not equal, we return false. if they are equal, we move the pointers towards each other. if we reach the end of the string, we return true.
//