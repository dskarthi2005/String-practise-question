public class printLowerCase {
    public static void main(String[] args) {
        String str = "wKnAmRkTlHiI";  

        System.out.println("Lowercase letters in the string:");

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i); 

           
            if (Character.isLowerCase(ch)) {
                System.out.println(ch);
            }
        }
    }
}
