import java.util.*;

public class missing {

    static int missingArr(int arr[]){
        int n = arr.length + 1;
        int sum = n*(n+1)/2;
        int arraySum = 0;
        for(int ele : arr){
            arraySum += ele;
        } 

        return sum - arraySum;


    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int ans = missingArr(arr);
        System.out.println(ans);

        sc.close();

    }
}
