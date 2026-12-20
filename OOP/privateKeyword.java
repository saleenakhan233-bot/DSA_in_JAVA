
    class Students {
        String name;
        double cgpa;
        private int Roll = 87;

       private void print(){
            System.out.println(name + " " + cgpa + " " + Roll);
        }

        public void p(){
            print();
        }
    
        
    }

public class privateKeyword {
    public static void main(String[] args){
        Students s1 = new Students();
        s1.p();
        s1.cgpa = 8.9;
        s1.name = "Khushi";
        System.out.println(s1.name);
        System.out.println(s1.cgpa);
        // System.out.println(s1.Roll);


        s1.p();
    }
    
}
