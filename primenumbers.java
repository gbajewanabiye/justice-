public class PrimeNumbers {
    public static void main(String[] args) {
        System.out.println("Prime numbers between 0 and 500:");

        for (int num = 0; num <= 500; num++) {
            if (isPrime(num)) {
                System.out.print(num + " ");
            }
        }
    }

    // Method to check whether a number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}