public class rotate90 {
    public static void main(String[] args){
        int[][] arr = {{2,8,3,4}, {7,2,1,6}, {5,5,4,1}, {3,1,8,2}};

        for(int i=1; i<arr.length; i++){
            for(int j=0; j<i; j++) {
                int temp = arr[i][j];
                 arr[i][j] = arr[j][i];
                 arr[j][i] = temp;
            }
        }

        for(int i=0; i<arr.length; i++){
            int stCol=0;
            int endCol=arr[0].length-1;

            while(stCol<endCol){
                int temp = arr[i][stCol];
                arr[i][stCol] = arr[i][endCol];
                arr[i][endCol] = temp;

                stCol++;
                endCol--;
            }
        }

         for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }
    }
    
}
