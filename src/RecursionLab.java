import java.util.Scanner;

public class RecursionLab {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int choice = input.nextInt();

        if (choice == 1) {
            int num = input.nextInt();
            printDigits(num);
        }

        else if (choice == 2) {
            int count = input.nextInt();

            if (count <= 0) {
                System.out.println("0");
            } else {
                double result = getSum(input, count) / (double) count;
                System.out.println(result);
            }
        }

        else if (choice == 3) {
            int number = input.nextInt();

            if (checkPrime(number, 2)) {
                System.out.println("Prime");
            } else {
                System.out.println("Composite");
            }
        }

        else if (choice == 4) {
            int n = input.nextInt();

            if (n < 0) {
                System.out.println("Factorial is not defined");
            } else {
                System.out.println(calcFactorial(n));
            }
        }

        else if (choice == 5) {
            int n = input.nextInt();

            if (n < 0) {
                System.out.println("0");
            } else {
                System.out.println(fibonacci(n));
            }
        }

        else if (choice == 6) {
            int x = input.nextInt();
            int y = input.nextInt();

            if (y < 0) {
                System.out.println("Negative power is not supported");
            } else {
                System.out.println(powerValue(x, y));
            }
        }

        else if (choice == 7) {
            int size = input.nextInt();
            reversePrint(input, size);
        }

        else if (choice == 8) {
            String str = input.next();

            if (allDigits(str, 0)) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }

        else if (choice == 9) {
            String str = input.next();
            System.out.println(getLength(str));
        }

        else if (choice == 10) {
            int a = input.nextInt();
            int b = input.nextInt();

            if (a < 0) a = -a;
            if (b < 0) b = -b;

            System.out.println(gcdValue(a, b));
        }

        input.close();
    }

    // Task 1
    static void printDigits(int n) {
        if (n < 0) {
            n = -n;
        }

        if (n < 10) {
            System.out.println(n);
            return;
        }

        printDigits(n / 10);
        System.out.println(n % 10);
    }

    // Task 2
    static int getSum(Scanner input, int n) {
        if (n == 0) {
            return 0;
        }

        int value = input.nextInt();
        return value + getSum(input, n - 1);
    }

    // Task 3
    static boolean checkPrime(int n, int i) {
        if (n < 2) {
            return false;
        }

        if (i * i > n) {
            return true;
        }

        if (n % i == 0) {
            return false;
        }

        return checkPrime(n, i + 1);
    }

    // Task 4
    static int calcFactorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * calcFactorial(n - 1);
    }

    // Task 5
    static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Task 6
    static int powerValue(int a, int b) {
        if (b == 0) {
            return 1;
        }

        return a * powerValue(a, b - 1);
    }

    // Task 7
    static void reversePrint(Scanner input, int n) {
        if (n <= 0) {
            return;
        }

        int temp = input.nextInt();
        reversePrint(input, n - 1);
        System.out.print(temp + " ");
    }

    // Task 8
    static boolean allDigits(String s, int i) {
        if (i == s.length()) {
            return true;
        }

        if (!Character.isDigit(s.charAt(i))) {
            return false;
        }

        return allDigits(s, i + 1);
    }

    // Task 9
    static int getLength(String s) {
        if (s.equals("")) {
            return 0;
        }

        return 1 + getLength(s.substring(1));
    }

    // Task 10
    static int gcdValue(int a, int b) {
        if (b == 0) {
            return a;
        }

        return gcdValue(b, a % b);
    }
}