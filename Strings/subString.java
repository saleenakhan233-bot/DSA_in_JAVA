public class subString {
    public static void main(String[] args){
        String s = "6759";
        int sum = 0;

        for(int i=0; i<s.length(); i++){
            for(int j=i+1; j<=s.length(); j++){
                System.out.print(s.substring(i, j) + " ");
                int n = Integer.parseInt((s.substring(i, j)));
                sum = sum + n;
                
                
            }
           
            System.out.println();
            
        }

        System.out.println(sum);
    }
    
}
