
public class classObject {
    public static class Student{
        String name;
        int rno;
        double cgpa;

        void print(){
            System.out.println(name + " " + rno + " " + cgpa);
        }
    }
    public static void main(String[] args){

        Student s1 = new Student();
        s1.name = "Saleena";
        s1.rno = 54;
        s1.cgpa = 9.24;

        Student s2 = new Student();
        s2.name = "Khushi";
        s2.rno = 33;
        s2.cgpa = 8.5;

        Student s3 = new Student();
        s3.name = "Aleesha";
        s3.rno = 7;
        s3.cgpa = 9.8;

       s1.print();
       s2.print();
       s3.print();

       change(s3);
       System.out.println(s3.cgpa);
        
    }

    public static void change(Student s){
      
        s.cgpa = 9.1;

    }
    
}
