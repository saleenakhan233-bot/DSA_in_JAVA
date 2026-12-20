import java.util.*;

public class rowMaxSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] arr = new int[m][n];
        int maxSum = Integer.MIN_VALUE;
        int row = -1;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i=0; i<m; i++){
             int sum = 0;
            for(int j=0; j<n; j++){
                sum += arr[i][j];
            }

            if(sum > maxSum){
                maxSum = sum;
                row = i;
            }
        }
       
        System.out.println(row + " " + maxSum);

    }
}
