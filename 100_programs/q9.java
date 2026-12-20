//Write a program to read the marks of 5 subjects and print the total and average.

import java.util.*;
public class q9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int m4 = sc.nextInt();
        int m5 = sc.nextInt();

        int total = m1 + m2 + m3 + m4 + m5;
        int average = total/5;

        System.out.println(total);
        System.out.println(average);

    }
    
}
