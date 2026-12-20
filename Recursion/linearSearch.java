import java.util.*;
public class linearSearch {

    public static boolean exist(int[] arr, int k, int idx){

        if(idx == arr.length) return false;

        if(arr[idx] == k){
            return true;
    }

    return exist(arr, k, idx+1);
}   
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        System.out.print(exist(arr, k, 0));
    }
    
}
