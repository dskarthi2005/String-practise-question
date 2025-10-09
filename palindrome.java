import java.util.*;
public class palindrome {
    public static void main(String[] args) {
        Scanner s1=new Scanner(System.in);
        System.out.print("Enter the String: ");
       String word = s1.nextLine();
        String str = word.toLowerCase();
        String reversed = new StringBuilder(str).reverse().toString();
        if (str.equals(reversed)) {
            System.out.println(word+" is a Palindrome");
        } else {
            System.out.println(word+" is Not Palindrome");
        }
    }
}