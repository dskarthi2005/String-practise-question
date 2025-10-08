import java.util.*;
public class UpperAndLowerPrint {
    public static void main(String[] args) {
        Scanner val=new Scanner(System.in);
        System.out.println("Enter the String :");
        String str=val.nextLine();
        System.out.println("Uppercase letters in the string:");
        int uppercount=0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i); 
           
            if (Character.isUpperCase(ch)) {
                uppercount++;
            }

        }
        System.out.println(uppercount);

          System.out.println("Lowercase letters in the string:");

          int lowercount=0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isLowerCase(ch)) {
            lowercount++;
            }

    }System.out.println(lowercount);
}
}