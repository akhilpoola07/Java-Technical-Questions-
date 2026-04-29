public class Leetcode2315 {
    public int countAsterisks(String s){
        int count =0;
        boolean indise =false;
        for (char c : s.toCharArray()){
            if (c=='|')indise =!indise;
            else if (c=='*' && !indise)count++;
        }
        return count;
    }
    public static void main(String[] args) {
        Leetcode2315 obj = new Leetcode2315();
        String s = "l|*e*et|c**o|*de|";
        int result = obj.countAsterisks(s);
        System.out.println(result); // Output: 2
    }
}
