public class Oop{
    public static void main(String[] args) {
        abstract class Demo {

            abstract void PrintInfo();
        }
    }

    class Employee extends Demo {
        void PrintInfo() {
            String name = "Ammu";
            int age = 21;
            float salary = 50000.0F;
            System.out.println(name);
            System.out.println(age);
            System.out.println(salary);
        }
    }



    }

