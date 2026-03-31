public class Animal {
   void makeSound(){
       System.out.println("Animals Sound");
   }

    public class Cat {
    }
}
//  child
class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Dog Barks = BOW BOW");
    }
    class Cat extends Animal {
        @Override
        void makeSound(){
            System.out.println("Cat meowsss");
        }
    }
}