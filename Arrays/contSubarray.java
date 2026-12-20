import java.util.Scanner;

public class contSubarray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        
        int k = sc.nextInt();
        int maxSum = Integer.MIN_VALUE;

        for(int i=0; i<=n-k; i++){
            for(int j=i; j<i+k; j++){
            System.out.print(arr[j] + " ");
        }
        System.out.println();
     }    

    }
}
