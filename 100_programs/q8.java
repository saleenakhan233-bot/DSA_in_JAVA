// Write a program to read a temperature in Celsius and convert it to Fahrenheit.

import java.util.*;
public class q8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int C = sc.nextInt();
        int F = (C * 9/5) + 32;

        System.out.println(F);
    }
}
