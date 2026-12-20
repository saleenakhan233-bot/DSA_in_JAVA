public class reverseRow {
    public static void main(String[] args){
        int[][] arr = {{6,9,2,7}, {1,3,7,2}, {9,9,4,5}};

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
