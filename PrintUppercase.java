public class PrintUppercase {
    public static void main(String[] args) {
        String str = "wKnAmRkTlHiI";  

        System.out.println("Uppercase letters in the string:");

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i); 

           
            if (Character.isUpperCase(ch)) {
                System.out.println(ch);
            }
        }
    }
}
