//Write a program to read the length and breadth of a rectangle and print its area and perimeter.

import java.util.*;
public class q5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        float length = sc.nextFloat();
        float breadth = sc.nextFloat();

        float area = length * breadth;
        float perimeter = 2 * (length + breadth);

        System.out.printf("%.2f" , area);
        System.out.println();
        System.out.printf("%.2f" , perimeter);

    }
    
}
