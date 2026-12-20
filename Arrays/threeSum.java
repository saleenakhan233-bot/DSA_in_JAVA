import java.util.Scanner;

public class threeSum {
        public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        boolean flag = false;

        for(int i=0; i<n-1; i++){
            for(int j=i+1; j<n-1; j++){
                for(int k=j+1; j<n-1; j++){
                if(arr[i] + arr[j] + arr[k] == 0){
                    flag = true;
                }

             }
        }
     
    }  

        if(flag == true){
            System.out.println("Found");
        }

        else{
             System.out.println("Not Found");

        }
}

}
