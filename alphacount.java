import java.util.*;
public class alphacount {
    public static void main(String[] args) {
        Scanner val=new Scanner(System.in);
        String values=val.nextLine();
       
        int count=0;
        for(int i=0;i<values.length();i++){
            if(values.charAt(i)>='A' && values.charAt(i)<='Z' || values.charAt(i)>='a' && values.charAt(i)<='z'){
                count++;
            }
           
        } System.out.println(count);
    }
    
}
