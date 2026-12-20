import java.util.*;
public class armstrong {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int org = n;
        int sum = 0;

        while(n!=0){
            int ld = n%10;
            n = n/10;
            int cube = ld*ld*ld;
            sum = sum + cube;
            
        }

        if(org == sum){
            System.out.println("Armstrong number");
        }
        
        else{
            System.out.println("Not an Armstrong number");
        }
    }
}
