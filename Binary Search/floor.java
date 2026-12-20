import java.util.*;

public class floor {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int x = sc.nextInt();

        int low = 0;
        int high = n-1;
        int idx = -1;

        while(low<=high){
            int mid = (low + high)/2;

            if(arr[mid] > x){
                high = mid - 1;
            }

            else{
                idx = mid;
                low = mid + 1;
            }
        }

        System.out.println("The floor is at index: " + idx);
    }
}
