import java.util.*;

public class findElement {
 public static void main(String[] args){

   Scanner sc = new Scanner(System.in);
   int n = sc.nextInt();
   int[] arr = new int[n];

   for(int i=0; i<n; i++){
    arr[i] = sc.nextInt();
   }

   int i = sc.nextInt();

   for(int j=0; j<n; j++){
    if(j==i){
        System.out.print(arr[j]);
    }
   }

    }
    
}
