import java.util.*;
public class removeCommon {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        String ans1 = " ";
        String ans2 = " ";

        for(int i=0; i<s1.length(); i++){
            char ch = s1.charAt(i);

            if(s2.indexOf(ch) == -1){
                ans1 = ans1 + ch; 
            }
        }

        for(int i=0; i<s2.length(); i++){
            char ch = s2.charAt(i);

            if(s2.indexOf(ch) == -1){
                ans2 = ans2 + ch;
            }
        }

        String str = (ans1.concat(ans2));

        if(str.length() == 0){
            System.out.println("-1");
        }

        else{
             System.out.println(str);
        }
    }
}
