import java.util.Scanner;
public class PrimeLoop {

    static int prime(int n) {
        int count = 0;
        for (int num = 2; ; num++) {
            boolean isPrime = true;

            for (int i = 2; i <= num / 2;
                 i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                count++;
                if (count == n) {
                    return num;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("nth prime" + prime(n));
    }
}