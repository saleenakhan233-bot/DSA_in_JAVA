// Write a program to swap two numbers using a third variable.

import java.util.*;
public class q6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.print(a);
        System.out.print(b);

        int temp = a;
             a = b;
             b = temp;

        System.out.println();
        System.out.print(a);
        System.out.print(b);
    }
}
