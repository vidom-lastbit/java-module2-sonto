public class LazyPrimeFactorization implements Runnable {

    private boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i < n; i++) {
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
                System.out.println("[Lazy] " + number);
            }
            number++;
            try {
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                System.out.println("Luồng Lazy bị gián đoạn.");
            }
        }
    }
}