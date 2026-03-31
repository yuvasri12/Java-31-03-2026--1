//Find the N number for prime numbers (2,3,5,7,11...N), solve it with for,
// while, do-while loops(Note: have a single class for this solution and
// have the separate loops as separate methods )

import java.util.Scanner;
public class PrimeNum {
    static int nPrime(int n) {
        int count = 0;

        for (int num = 2; ; num++) {
            boolean isPrime = true;

            for (int i = 2; i <= num / 2; i++) {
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

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        System.out.println("N Prime Number is: " + nPrime(n));
    }
}

