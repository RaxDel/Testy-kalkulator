public class Calculator {

    public int add_numbers(int a, int b) {
        return a + b;
    }

    public boolean is_even(int n) {
        return n % 2 == 0;
    }

    public double celsius_to_fahrenheit(double celsius) {
        return (celsius * 9/5) + 32;
    }

    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Silnia z liczby ujemnej nie istnieje!");
        }
        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public boolean is_prime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}