//reverse string 
//leetcode 344- reverse string

//problem statement: https://leetcode.com/problems/reverse-string/
public class Solution {
    public void reverseString(char[] s) {
        int i=0;
        int j=s.length-1;
        while(i<j){
            char temp=s[i];
            s[i]=s[j];
            s[j]=temp;
            i++;
            j--;
        }
    }
}
