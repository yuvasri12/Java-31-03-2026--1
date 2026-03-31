public class DEMO1 {

    // => Method without no return
    static void mymethod(){

    }//
    //  =>calling a method
    static void  demoMethod() {
        System.out.println("Just calling the method");
    }

    public static void main(String[] args) {
        demoMethod();
        demoMethod1("Rose");  // param method
        demoMethod1("Tulip");
        demoMethod1("Jasmine");
    }//

     // => method with parameters / arg
    static void demoMethod1 (String Flowers){
        System.out.println(Flowers);
    }
}
