import java.util.*;

public class zeroCountDesc {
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

            if(arr[mid] > 0){
                low = mid + 1;
            }

            else if(arr[mid] < 0){
                high = mid - 1;
            }

            else{
                result = mid;
                high = mid - 1;
            }
        }

        for(int i=result; i<=arr.length-1; i++){
            if(arr[result] == 0){
                count++;
            }
        }

        System.out.println(count);
    }
    
}
