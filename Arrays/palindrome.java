import java.util.*;
public class palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

    int i=0; 
    int j = arr.length-1;
    boolean isPalindrome = true;

    while(i<j){
        if(arr[i] != arr[j]){
           isPalindrome = false;
            break;
        }
        
        i++;
        j--;
    }

   
    if(isPalindrome == true){
        System.out.println("Palindrome");
    }

    else{
        System.out.println("Not a Palindrome"); 
    }

    }
}
