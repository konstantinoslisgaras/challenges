package gr.aueb.cf.ch10summertests;

public class Exercise13 {

    public static void main(String[] args) {
        System.out.println(fibonacciFinder(5));
        System.out.println(fibonacciFinder(7));
        System.out.println(fibonacciFinder(49));
    }

    static long fibonacciFinder(int n) {
        long[] fibArray = fibonacciBuilder();
        return fibArray[n];
    }

    static long[] fibonacciBuilder() {
        long[] fib = new long[50];
        fib[0] = 0;
        fib[1] = 1;

        for (int i = 2; i <= 49; i++) {
            fib[i] = fib[i - 2] + fib[i - 1];
        }

        return fib;
    }
}
