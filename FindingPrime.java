import java.sql.SQLOutput;

public class FindingPrime {
    public static void main(String[] args) {
        int i;
        int j;


        for( i=2; i<=10; i++){
            boolean isPrime = true;
           for(j=2; j<i;j++){
               if(i%j == 0){
                   System.out.println("not a prime number -->"+ i);
                   isPrime = false;
                   break;
               }
           }
           if (isPrime)
                System.out.println("prime number  -->" + i);

        }
    }


}
