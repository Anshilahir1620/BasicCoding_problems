class BasicProblem {

    static int add(int a, int b) {

        while (b != 0) {
            int carry = (a & b) << 1;
            a = a ^ b;
            b = carry;
        }

        return a;
    }

    static int sub(int a, int b) {

        while (b != 0) {
            int borrow = (~a & b) << 1;
            a = a ^ b;
            b = borrow;
        }

        return a;
    }
    static int multiply(int a, int b) {

    int result = 0;

    while (b > 0) {

        if ((b & 1) == 1) {
            result += a;
        }

        a = a << 1;
        b = b >> 1;
    }

    return result;
}
static int divide(int a, int b) {

    if (b == 0) {
        throw new ArithmeticException("Division by zero");
    }

    int count = 0;

    while (a >= b) {
        a = a - b;
        count++;
    }

    return count;
}

static int remainder(int a, int b) {

    if (b == 0) {
        throw new ArithmeticException("Division by zero");
    }

    while (a >= b) {
        a = a - b;
    }

    return a;
}
    public static void main(String[] args) {

        int num1 = 10;
        int num2 = 30;
        int num3 = 20;

        int result = add(add(num1, num2), num3);
        int result2 = sub(sub(num1, num2), num3);

        System.out.println(result); //60
        System.out.println(result2); //30-10=20-20=0

    }
}