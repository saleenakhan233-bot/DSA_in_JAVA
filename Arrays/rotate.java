import java.util.*;

public class rotate {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int d = sc.nextInt();


        int i=0; 
        int j=d-1;
        while(i<j){
            int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
                j--;
}

           int k = d;
           int l = n-1;         
           
           while(k<l){
            int temp = arr[k];
                arr[k] = arr[l];
                arr[l] = temp;

                k++;
                l--;
}


               int m = 0;
               int o = n-1;         
           
           while(m<o){
            int temp = arr[m];
                arr[m] = arr[o];
                arr[o] = temp;

                m++;
                o--;
}

                for(int sal : arr){
                System.out.print(sal + " ");

            }


    }
    
}
