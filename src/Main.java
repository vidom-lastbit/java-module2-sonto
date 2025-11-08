public class Main {
    public static void main(String[] args) {
        LazyPrimeFactorization lazy = new LazyPrimeFactorization();
        OptimizedPrimeFactorization optimized = new OptimizedPrimeFactorization();

        Thread thread1 = new Thread(lazy);
        Thread thread2 = new Thread(optimized);

        System.out.println("Bắt đầu tìm số nguyên tố...");
        thread1.start();
        thread2.start();
    }
}