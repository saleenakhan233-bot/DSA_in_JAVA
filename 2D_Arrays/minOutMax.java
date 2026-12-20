import java.util.*;

public class minOutMax {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] arr = new int[m][n];
        int[] result = new int[arr.length];
       

         for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i=0; i<m; i++){
            int max = Integer.MIN_VALUE;
            for(int j=0; j<n; j++){
                if(arr[i][j]>max)
                max = arr[i][j];
            }

        
        result[i] = max;

        }

        int min = Integer.MAX_VALUE;
        for(int i=0; i<result.length; i++){
            if(result[i]<min)
                min = result[i];
        }

        System.out.println(min);
       
   }

}
