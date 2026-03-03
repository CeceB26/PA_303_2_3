package PA_303_2_3;

public class OperatorsAndNumbers {

    public static void main(String[] args) {

        // ------------------------------------------------------------
        // 1) LEFT SHIFT (<<) by 1
        // ------------------------------------------------------------
        System.out.println("=== 1) LEFT SHIFT (<<) by 1 ===");

        leftShiftByOne(2);
        leftShiftByOne(9);
        leftShiftByOne(17);
        leftShiftByOne(88);

        // ------------------------------------------------------------
        // 2) RIGHT SHIFT (>>) by 2
        // ------------------------------------------------------------
        System.out.println("\n=== 2) RIGHT SHIFT (>>) by 2 ===");

        rightShiftByTwo(150);
        rightShiftByTwo(225);
        rightShiftByTwo(1555);
        rightShiftByTwo(32456);

        // ------------------------------------------------------------
        // 3) BITWISE AND (&) + OR (|)
        // ------------------------------------------------------------
        System.out.println("\n=== 3) BITWISE AND (&) and OR (|) ===");

        int x = 7;
        int y = 17;
        int z;

        System.out.println("x = " + x + " (bin " + Integer.toBinaryString(x) + ")");
        System.out.println("y = " + y + " (bin " + Integer.toBinaryString(y) + ")");

        // Prediction:
        // 7  = 00111
        // 17 = 10001
        // AND= 00001 -> decimal 1, binary 1
        z = x & y;
        System.out.println("\nAND Prediction: decimal 1, binary 1");
        System.out.println("z = x & y = " + z + " (bin " + Integer.toBinaryString(z) + ")");

        // Prediction:
        // 7  = 00111
        // 17 = 10001
        // OR = 10111 -> decimal 23, binary 10111
        z = x | y;
        System.out.println("\nOR Prediction: decimal 23, binary 10111");
        System.out.println("z = x | y = " + z + " (bin " + Integer.toBinaryString(z) + ")");

        // ------------------------------------------------------------
        // 4) POSTFIX INCREMENT DEMO (value before and after)
        // ------------------------------------------------------------
        System.out.println("\n=== 4) Postfix increment (x++) ===");

        int p = 10;
        System.out.println("Before increment: p = " + p);
        p++;
        System.out.println("After increment:  p = " + p);

        // ------------------------------------------------------------
        // 5) THREE WAYS TO INCREMENT BY 1 (multiple times)
        // ------------------------------------------------------------
        System.out.println("\n=== 5) Three ways to increment by 1 (multiple times) ===");

        int a = 3;
        System.out.println("Start: a = " + a);

        // Way 1: a = a + 1
        a = a + 1;
        System.out.println("After a = a + 1: a = " + a);

        // Way 2: a += 1
        a += 1;
        System.out.println("After a += 1:    a = " + a);

        // Way 3: ++a
        ++a;
        System.out.println("After ++a:       a = " + a);

        // Do it multiple times again (still incrementing by 1)
        a++;
        System.out.println("After a++:       a = " + a);
        a += 1;
        System.out.println("After a += 1:    a = " + a);
        a = a + 1;
        System.out.println("After a = a + 1: a = " + a);

        // ------------------------------------------------------------
        // 6) PREFIX vs POSTFIX in an expression
        // ------------------------------------------------------------
        System.out.println("\n=== 6) Prefix (++x) vs Postfix (x++) in an expression ===");

        int m = 5;
        int n = 8;

        // Prefix: increments m first, then adds
        int sumPrefix = ++m + n;
        System.out.println("Using prefix (++m):");
        System.out.println("sum = ++m + n = " + sumPrefix + " (should be 14)");
        System.out.println("m is now: " + m);

        // Reset m back to 5
        m = 5;

        // Postfix: adds first, then increments m
        int sumPostfix = m++ + n;
        System.out.println("\nUsing postfix (m++):");
        System.out.println("sum = m++ + n = " + sumPostfix + " (should be 13)");
        System.out.println("m is now: " + m);
    }

    // Helper: left shift by 1 with prediction comment and outputs
    private static void leftShiftByOne(int startValue) {
        int x = startValue;

        System.out.println("\nStart x = " + x + " (bin " + Integer.toBinaryString(x) + ")");

        // Prediction:
        // Left shift by 1 multiplies by 2.
        // predicted decimal = startValue * 2
        // predicted binary  = original binary with one 0 appended at the right
        int predictedDecimal = startValue * 2;

        // Note: predicted binary shown as concept; real binary printed below.
        System.out.println("// Prediction: decimal " + predictedDecimal
                + ", binary " + Integer.toBinaryString(startValue) + "0");

        x = x << 1;

        System.out.println("After x << 1: x = " + x + " (bin " + Integer.toBinaryString(x) + ")");
    }

    // Helper: right shift by 2 with prediction comment and outputs
    private static void rightShiftByTwo(int startValue) {
        int x = startValue;

        System.out.println("\nStart x = " + x + " (bin " + Integer.toBinaryString(x) + ")");

        // Prediction:
        // Right shift by 2 divides by 4 (integer division) for non-negative values.
        // predicted decimal = startValue / 4
        int predictedDecimal = startValue / 4;

        System.out.println("// Prediction: decimal " + predictedDecimal
                + ", binary " + Integer.toBinaryString(predictedDecimal));

        x = x >> 2;

        System.out.println("After x >> 2: x = " + x + " (bin " + Integer.toBinaryString(x) + ")");
    }
}