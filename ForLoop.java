public class ForLoop {
    public static void main(String[] args){

        String word = "Hello";
        for (int i = 0; i < word.length(); i++) {
            char character = word.charAt(i);
            System.out.println(character);
        }
    }
}
