// Write a program to read two numbers and print their sum, difference, product and quotient.

import java.util.*;
public class q3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int sum = a+b;
        int difference = a-b;
        int product = a*b;
        int quotient = a/b;

        System.out.println(sum);
        System.out.println(difference);
        System.out.println(product);
        System.out.println(quotient);

    }
    
}
