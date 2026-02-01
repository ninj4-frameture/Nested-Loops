import java.util.Scanner;

class Main {
    // public method
    public static void main(String[] args) {
        // scanner object
        Scanner scn = new Scanner(System.in);
        // variable to store user input
        System.out.println("Enter the number of prime numbers to check:");
        int t = scn.nextInt();
        // outer loop-checking if the number is greater than initialized number
        for (int i = 1; i < t; i++) {
            System.out.println("Enter the first number to check:");
            int n = scn.nextInt();// the number to test whether is prime is not
            int count = 0;
            for (int div = 2; div * div <= n; div++) {
                if (n % div == 0) {
                    // not prime
                    count++;
                    break;
                }
            }
            // print result
            if (count == 0) {
                System.out.println("The number is a prime number");
            } else {
                System.out.println("The number is not a prime number");
            }
        }
        // close the scanner
        scn.close();
    }
}
