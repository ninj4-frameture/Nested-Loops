import java.util.Scanner;

class Main2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number to get the prime factors for:");
        int x = input.nextInt();
        for (int div = 2; div * div <= x; div++) {
            // check if the number is divisible by the number entered by user
            while (x % div == 0) {
                // print the prime factors
                System.out.println(div + " ");// each number is on itsown line
                x = x / div;
            }
        }
        // user enters 1
        if (x != 1) {
            System.out.println(x);
        }
        // close scanner
        input.close();
    }
}