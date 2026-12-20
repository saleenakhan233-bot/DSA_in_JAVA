import java.util.*;
public class single {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        if(n == 1) System.out.println(arr[0]);
        if(arr[0] != arr[1]) System.out.println(arr[0]);
        if(arr[n-1] != arr[n-2]) System.out.println(arr[n-1]);

        int low = 0;
        int high = n-1;

        while(low<=high){
            int mid = low + (high - low)/2;

            if(arr[mid] != arr[mid-1] && arr[mid] != arr[mid+1]){
                System.out.println(arr[mid]);
                return;
            }
             
            int f = mid;
            int s = mid;

            if(arr[mid] == arr[mid-1]){
                f = mid-1;
            }

            else{
                s = mid+1;
            }

            int leftCount = f - low;
            int rightCount = high - s;

            if(leftCount%2==0){
                low = s+1;
            }

            else{
                high = f-1;
            }
        }

        System.out.println(arr[low]);
    }
}
