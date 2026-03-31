
public class exception {
    public exception(String msg) {
    }

    public static void main(String[] args) {


    try {
        int a = 5/0;
    }
    catch (ArithmeticException e ) {
        System.out.println("you cannot divide by zero");
    }
}
}
