import java.util.*;

public class searchM2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int x = sc.nextInt();
        boolean flag = false;

        for(int i=0; i<n; i++){
            if(arr[i] == x){
            flag = true;
            break;
        }
    }  

        if(flag){
            System.out.println("Target exists in Array");
        }

        else{
            System.out.println("Target Missing in Array");
        }
 
    }
    
}
