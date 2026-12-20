// Write a program to read the radius of a circle and print its area and circumference.

import java.util.*;
public class q4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        float pi = (float) 3.14;

        float area = pi*r*r;
        float circumference = 2 * pi * r;

        System.out.println(area);
        System.out.println(circumference);
    }
    
}
