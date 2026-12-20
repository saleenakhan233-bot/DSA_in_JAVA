import java.util.*;

public class betterBubble {

    public static void print(int[] arr){
    for(int ele : arr){
        System.out.print(ele + " ");
    }

    System.out.println();
 }
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0;i<n; i++){
            arr[i] = sc.nextInt();
        }

        for(int i=0; i<n-1; i++){
            boolean isSorted = true;
            for(int j=0; j<n-1-i; j++){            //n-1-i isliye kiya taaki last me jo element unn ki sahi jagah par pahunch gaye hai unn ki checking na ho
                if(arr[j] > arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;

                isSorted = false;
                }
            }

            if(isSorted == true)  break;
        }

    print(arr);

    }
    
}
