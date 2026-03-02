public class Main {
    private static final int N = 1 << 20; // 2^20
    private static final int DATA_SIZE = 950000; // Use first 950k
    private static KeyValuePair[] data;

    public static void main(String[] args) {
        generateData();

        double[] loadFactors = {0.75, 0.80, 0.85, 0.90, 0.95};

        System.out.println("Load Factor\tOpen Hashing (ms)\tChained Hashing (ms)");

        for (double lf : loadFactors) {
            int m = (int)(DATA_SIZE / lf);

            m = nextPrime(m);

            double openTime = timeOpenHashing(m);
            double chainedTime = timeChainedHashing(m);

            System.out.printf("%.2f\t\t%.2f\t\t\t%.2f\n",
                    lf, openTime, chainedTime);
        }
    }

    private static void generateData() {
        Integer[] keys = new Integer[N];
        for (int i = 0; i < N; i++) {
            keys[i] = i + 1;
        }

        java.util.Collections.shuffle(java.util.Arrays.asList(keys));

        data = new KeyValuePair[DATA_SIZE];
        for (int i = 0; i < DATA_SIZE; i++) {
            String key = keys[i].toString();
            String value = String.valueOf(i + 1);
            data[i] = new KeyValuePair(key, value);
        }
    }

    private static double timeOpenHashing(int m) {
        final int RUNS = 30;
        long totalTime = 0;

        for (int run = 0; run < RUNS; run++) {
            openHash oh = new openHash(m);

            for (KeyValuePair kv : data) {
                oh.insert(kv.key, kv.value);
            }

            long start = System.currentTimeMillis();

            for (KeyValuePair kv : data) {
                oh.lookup(kv.key);
            }

            for (int i = 0; i < 10000; i++) {
                oh.lookup("nonexistent" + i);
            }

            long end = System.currentTimeMillis();
            totalTime += (end - start);
        }

        return totalTime / (double) RUNS;
    }

    private static double timeChainedHashing(int m) {
        final int RUNS = 30;
        long totalTime = 0;

        for (int run = 0; run < RUNS; run++) {
            chainedHash ch = new chainedHash(m);

            for (KeyValuePair kv : data) {
                ch.insert(kv.key, kv.value);
            }

            long start = System.currentTimeMillis();

            for (KeyValuePair kv : data) {
                ch.lookup(kv.key);
            }

            for (int i = 0; i < 10000; i++) {
                ch.lookup("nonexistent" + i);
            }

            long end = System.currentTimeMillis();
            totalTime += (end - start);
        }

        return totalTime / (double) RUNS;
    }

    private static int nextPrime(int n) {
        while (!isPrime(n)) {
            n++;
        }
        return n;
    }

    private static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }
        return true;
    }
}