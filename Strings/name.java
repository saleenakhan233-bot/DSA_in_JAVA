import java.util.*;
public class name {
    static void reverse(String name, int index){
        if(index<0)
            return;
        System.out.print(name.charAt(index));
        reverse(name, index-1);
    }
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String name = sc.nextLine();
    reverse(name, name.length()-1);
    }
}
