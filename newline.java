import java.util.*;
public class newline {
    public static void main(String[] args) {
        Scanner num=new Scanner(System.in);
        System.out.print("Enter the String:");
        String values=num.nextLine();
     char val[]=values.toCharArray();
     for(char a:val){
        System.out.println(a);
     }
}
}

