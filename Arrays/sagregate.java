import java.util.*;

public class sagregate {
static void sag(int[] arr){
        int num0 = 0;
        int num1 = 0;
        int n = arr.length;

        for(int ele : arr){
            if(ele == 0)
                num0++;
            else
            num1++;
         }

        for(int i=0; i<num0; i++){
            arr[i] = 0;
        }

        for(int i=num1; i<n; i++){
            arr[i] = 1;
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        sag(arr);
        for(int num : arr){
        System.out.print(num + " ");
    }

    }
    
}
