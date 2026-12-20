import java.util.*;

public class basic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String str = "aleesha";
        int n = s.length();
        int m = sc.nextInt();
        

        System.out.println(s);
        System.out.println(n);
        System.out.println(s.charAt(4));
        System.out.println(s.indexOf('a'));
        System.out.println(s.lastIndexOf('a'));
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
        System.out.println(s.contains("sal"));
        System.out.println(s.contains("sana"));
        System.out.println(s.startsWith("sale"));
        System.out.println(s.endsWith("ena"));
        System.out.println(s.compareTo(str));
        System.out.println(s.concat(str));
        s = s + "khan";
        s = s + 10;
        System.out.println(s);
        System.out.println(Integer.toString(m));
        String p = "1234567";
        System.out.println(Integer.parseInt(p));
        System.out.println(p+1);
        char[] arr = s.toCharArray();

        for(char ch : arr){
        System.out.print(ch + " ");
        }
        
        System.out.println(s.substring(3));
        System.out.println(s.substring(1,3));
        System.out.println(s.equals(str));






    }
}
