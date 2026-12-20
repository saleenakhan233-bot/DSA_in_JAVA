import java.util.*;

public class oneCountDesc {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        
        int low = 0;
        int high = arr.length-1;
        int result = -1;
        int count = 0;

        while(low<=high){
            int mid = low + (high - low)/2;

            if(arr[mid] > 1){
                low = mid + 1;
            }

            else if(arr[mid] < 1){
                high = mid - 1;
            }

            else{
                result = mid;
                low = mid + 1;
            }
        }
   
        for(int i=result; i>=0; i--){
            if(arr[result] == 1){
                count++;
            }
        }

        System.out.println(count);
    }
    
}
