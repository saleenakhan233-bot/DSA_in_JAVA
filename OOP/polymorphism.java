public class polymorphism {
    public static class Dog{
        void speak(){
            System.out.println("Bhow Bhow");
        }
    }

     public static class Cat{
        void speak(){
            System.out.println("Meow Meow");
        }
    }

     public static class Lion{
        void speak(){
            System.out.println("Grrrrr");
        }
    }

     public static class Pikachu{
        void speak(){
            System.out.println("Pika Pika");
        }
    }

     public static class Human{
        void speak(){
            System.out.println("Hello");
        }
    }

    public static void main(String[] args){
        Dog d = new Dog();
        Cat c = new Cat();
        Lion l = new Lion();
        Pikachu p = new Pikachu();
        Human h = new Human();

        d.speak();;
        c.speak();
        l.speak();
        p.speak();
        h.speak();
    }
    
}
