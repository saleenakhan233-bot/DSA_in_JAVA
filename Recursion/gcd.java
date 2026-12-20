import java.util.*;
public class gcd {

    public static int hcf(int a, int b){
        if(a==0) return b;
        return hcf(b%a, a);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        hcf(a, b);
        System.out.println(hcf(a, b));
    }
    
}
