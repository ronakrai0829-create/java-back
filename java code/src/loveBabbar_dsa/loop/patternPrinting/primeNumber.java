package loveBabbar_dsa.loop.patternPrinting;

public class primeNumber {
    static void main() {
        for (int num = 2; num <= 100; num++) {

            boolean isPrime = true;

            for (int i = 2; i < num; i++) {

                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(num);
            }
        }
        }
    }



