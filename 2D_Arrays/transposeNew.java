import java.util.Scanner;

public class transposeNew {
  public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] arr = new int[m][n];
        int[][] b = new int[n][m];

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i=0; i<b.length; i++){
            for(int j=0; j<b[0].length; j++) {
                b[i][j] = arr[j][i];
            }
        }
        
        for(int i=0; i<b.length; i++){
            for(int j=0; j<b[0].length; j++){
                System.out.print(b[i][j] + " ");
            }

            System.out.println();
        }
  }
}
