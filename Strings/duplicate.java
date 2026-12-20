import java.util.*;
public class duplicate {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
   
    
    // keep only first occurrence of duplicate

    // String s = sc.nextLine();
    // StringBuilder ans = new StringBuilder();

    // for(int i=0; i<s.length(); i++){
    //     char ch = s.charAt(i);

    //     if(ans.indexOf(String.valueOf(ch)) == -1){
    //         ans.append(ch);
    //     }

    // }

    // System.out.print(ans);


    //Remove all the occurrence of duplicate

    String s = sc.nextLine();
    String ans = " ";

    for(int i=0; i<s.length(); i++){
        char ch = s.charAt(i);

        if(s.indexOf(ch) == s.lastIndexOf(ch)){
            ans = ans + ch;
        }
    }
    
    System.out.println(ans);

    }
    
}
