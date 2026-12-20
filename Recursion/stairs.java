import java.util.*;
public class stairs {

    public static int count(int n){
        if(n<=2) return n;
        return count(n-1) + count(n-2);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        count(n);
        System.out.println(count(n));
    }
}
