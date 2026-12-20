import java.util.*;
public class sqrt {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        if(n==0) System.out.println("0");
        
        int low = 1;
        int high = n;

        while(low<=high){
            int mid = low + (high - low)/2;

            
            if(mid == n/mid){
                 System.out.println(mid);
                break;
            } 

            else if(mid > n/mid){
                 high = mid -1 ;
                 break;
            }

            else low = mid + 1;
        }

        System.out.println(high);
    }
}
