public class recursion {

    public static void college(){
        System.out.println("Parul Institute of Engineering and Technology");
    }

public static void branch(){
    System.out.println("CSE IEP Microsoft");
    college();
}

    public static void name(){
        System.out.println("Saleena Khan");
        branch();
    }
    public static void main(String[] args){

        name();
    }
    
}
