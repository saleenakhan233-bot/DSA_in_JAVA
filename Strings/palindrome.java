import java.util.*;

public class palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int i=0;
        int j = s.length()-1;

        while(i<=j){
            if(s.charAt(i)!=s.charAt(j))
                System.out.println("Not a Palindrome");
                i++;
                j--;

                break;
        }

        System.out.println("Palindrome");
    }
}
