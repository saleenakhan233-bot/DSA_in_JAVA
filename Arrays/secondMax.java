import java.util.*;

public class secondMax {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int max = arr[0];
        int smax = arr[0];
        // int tmax = arr[0];

        for(int i=0; i<n; i++){
        if(arr[i] > max){
            max = arr[i];
        }
      }

      
        for(int i=0; i<n; i++){
        if(arr[i] > smax && arr[i] != max){
            smax = arr[i];
        }
      }


    //   for(int i=0; i<n; i++){
    //     if(arr[i] > tmax && arr[i] != smax){
    //         tmax = arr[i];
    //     }
    //   }

      System.out.println(max);
      System.out.println(smax);
    //    System.out.println(tmax);

    }
    
}
