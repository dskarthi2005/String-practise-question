import java.util.*;
public class digitfollowlatters {
    public static void main(String args[]){
        Scanner val=new Scanner(System.in);
        String values=val.nextLine();
        for(int i=0;i<values.length();i++){
            if(Character.isDigit(values.charAt(i))){
                System.out.print(values.charAt(i));
            }
             
                }
                 for(int i=0;i<values.length();i++){
            if(Character.isLetter(values.charAt(i))){
                System.out.print(values.charAt(i));
            }
               
    }
    
}
}
