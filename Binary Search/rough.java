import java.util.*;

public class rough {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();
        
        int low = 0;
        int high = arr.length-1;
        int result = -1;
        int count = 0;
        
        while(low<=high){
            int mid = low + (high - low)/2;
            
            if(arr[mid] > target){
                high = mid - 1;
            }
            
            else if(arr[mid] > target){
                low = mid + 1;
            }
            
            else{
                result = mid;
                high = mid -1;
            }
        }
        
        while(arr[result] == target){
            count++;
        }
        
        System.out.println(count);
        
    }
}
