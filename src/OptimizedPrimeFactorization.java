public class OptimizedPrimeFactorization implements Runnable {

    private boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        int limit = (int) Math.sqrt(n);
        for (int i = 2; i <= limit; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void run() {
        int number = 2;
        while (true) {
            if (isPrime(number)) {
                System.out.println("[Optimized] " + number);
            }
            number++;
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                System.out.println("Luồng Optimized bị gián đoạn.");
            }
        }
    }
}