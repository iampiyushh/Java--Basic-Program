class Animal{

    void sound(){
        System.out.println("Animal makes sound:");
    }

}
class Dog extends Animal{
     @Override
    void sound(){
        System.out.println(" Dog barks");
    }
    void run(){
        System.out.println(" Dog can run fast");

    }
}
class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Cat Meows");
    }

     void posture(){
        System.out.println("Cat can run fast");
}}

public class program16{

    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
        

        Cat c = new Cat();
        c.sound();
        c.posture();
    }
}