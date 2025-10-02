import java.util.Scanner;
import java.math.BigInteger;

/**
 * Клас, що представляє число Фібоначчі та його номер.
 */
class FibonacciNumber {
    private int index;
    private BigInteger value;

    public FibonacciNumber(int index, BigInteger value) {
        this.index = index;
        this.value = value;
    }

    public boolean isCube() {
        BigInteger n = this.value;
        if (n.equals(BigInteger.ZERO)) {
            return true; // 0 є кубом 0
        }
        if (n.equals(BigInteger.ONE)) {
            return true; // 1 є кубом 1
        }
        BigInteger root = binarySearchCbrt(n);
        return root.pow(3).equals(n);
    }

    /**
     * Бінарний пошук кубічного кореня.
     */
    private BigInteger binarySearchCbrt(BigInteger n) {
        BigInteger low = BigInteger.ONE;
        BigInteger high = n;
        while (low.compareTo(high) <= 0) {
            BigInteger mid = low.add(high).shiftRight(1);
            int cmp = mid.pow(3).compareTo(n);
            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                low = mid.add(BigInteger.ONE);
            } else {
                high = mid.subtract(BigInteger.ONE);
            }
        }
        return high;
    }

    @Override
    public String toString() {
        return "F(" + index + ") = " + value + (isCube() ? " (куб)" : "");
    }
}

/**
 * Головний клас програми.
 */
public class Main {
    /**
     * Обчислює числа Фібоначчі до заданого номера.
     * @param n Номер останнього числа Фібоначчі
     * @return Масив об'єктів FibonacciNumber
     */
    public static FibonacciNumber[] computeFibonacciNumbers(int n) {
        FibonacciNumber[] fibNumbers = new FibonacciNumber[n];
        BigInteger a = BigInteger.ONE;
        BigInteger b = BigInteger.ONE;
        for (int i = 0; i < n; i++) {
            fibNumbers[i] = new FibonacciNumber(i + 1, a);
            BigInteger next = a.add(b);
            a = b;
            b = next;
        }
        return fibNumbers;
    }

    /**
     * Головна функція програми.
     * @param args Аргументи командного рядка
     */
    public static void main(String[] args) {
        int n;
        if (args.length > 0) {
            n = Integer.parseInt(args[0]);
        } else {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Введіть кількість чисел Фібоначчі (N): ");
            n = scanner.nextInt();
            scanner.close();
        }

        if (n <= 0) {
            System.out.println("N має бути додатнім цілим числом.");
            return;
        }

        FibonacciNumber[] fibNumbers = computeFibonacciNumbers(n);

        System.out.println("Перші " + n + " чисел Фібоначчі:");
        for (FibonacciNumber fib : fibNumbers) {
            System.out.println(fib);
        }
    }
}
