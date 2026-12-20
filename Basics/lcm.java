import java.util.Scanner;

public class lcm {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        int originalA = a;
        int originalB = b;

        while(b!=0){
            int rem = a%b;
            a = b;
            b = rem;

        }
        int l = (originalA * originalB) / a;
        System.out.println(l);
    } 
}
