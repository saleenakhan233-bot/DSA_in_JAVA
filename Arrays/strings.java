

public class strings{
    public static void main(String[] args){

        //type1
        String str = "Hello World!";
        System.out.println(str);

        //type2
        String str2 = new String("Hello JAVA");
        String str3 = new String("Hello JAVA");

        System.out.println(str2);
        System.out.println(str2.length());
        System.out.println(str2.charAt(4));
        System.out.println(str2.substring(6));
        System.out.println(str2.substring(3, 8));
        System.out.println(str2.substring(3, str2.length()));
        System.out.println(str2.concat("programming"));
        System.out.println(str2.concat(str));
        System.out.println(str2.indexOf("l"));
        System.out.println(str2.indexOf("z"));
        System.out.println(str2.indexOf("JA"));
        System.out.println(str2.indexOf("l", 4));
        System.out.println(str2.indexOf("Ja", 13));
        System.out.println(str2.equals("Hello"));
        System.out.println(str2.equals(str3));

        // str2.charAt(0) = 'h';

        // for(int i=0; i<str2.length(); i++){
        //     if(str2.charAt(i) >= 'A' && str2.charAt(i) <= 'Z'){
        //         str2.charAt(i) = (str2.charAt(i)-'A') + 'a';
        //     }
        // }

    
        String s1 = "Hello I am Adi";
        String s2 = "Hello I am Adi";
        String s3 = new String("Hello I am Adi");
        String s4 = new String("Hello I am Adi");


        char[] arr = str2.toCharArray();
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i] + " ");
                }

                for(int i=0; i<arr.length; i++){
                 if(arr[i] >= 'A' && arr[i] <='z'){
                    arr[i] = (char)(arr[i] - 'A' + 'a');
                 } 
                }   

                for(int i=0; i<arr.length; i++){
            System.out.println(arr[i] + " ");
                }

                System.out.println();
                System.out.println(String.valueOf(arr));
                
                
        System.out.println(s1.equals(s2));
        System.out.println(s1==s2);
        System.out.println(s3.equals(s4));
        System.out.println(s3==s4);
        System.out.println(s1==s4);
        System.out.println(str2.toLowerCase());
        str2 = str2.toLowerCase();
        str2 = str2.toUpperCase();
        System.out.println(str2);

        




        

    }
    }
