import java.util.*;
public class palindromeString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int i = 0;
        int j = s.length()-1;
        boolean found = true;

        while(i<=j){
            if(s.charAt(i) != s.charAt(j)){
                found = false;
                break;
        }

        else{
            i++;
            j--;
        }
        }

        if(found){
            System.out.println("Palindrome");
        }

        else{
            System.out.println("Not a Palindrome");
        }
    }
}
