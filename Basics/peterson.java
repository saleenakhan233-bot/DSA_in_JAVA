import java.util.*;
public class peterson {

    public static int factorial(int n){
        int fact = 1;
        for(int i=1; i<=n; i++){
            fact = fact * i;
        }

        return fact;

    }
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int org = n;
    int sum = 0;

    while(n!=0){
        int ld = n%10;
        n = n/10;
        sum = sum + factorial(ld);

       
    }

    if(sum == org){
        System.out.println("Peterson Number");
    }

    else{
        System.out.println("Not a Peterson Number");
    }

    }
    
}
