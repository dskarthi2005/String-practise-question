import java.util.Scanner;
public class reverseString {
    public static void main(String args[]){
        Scanner values=new Scanner(System.in);
        String val=values.nextLine();
        StringBuilder values1=new StringBuilder(val).reverse();
        System.out.println(values1);
       
    }
    
}
