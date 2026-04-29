//Remove a specific character from a string
public class Removechar {
    public static void main(String[] args) {
        String str = "Hello World";
        char charToRemove = 'l';
        String result = str.replace(Character.toString(charToRemove), "");
        System.out.println("String after removing '" + charToRemove + "': " + result);
    }
}
