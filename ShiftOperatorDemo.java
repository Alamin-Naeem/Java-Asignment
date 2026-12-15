public class ShiftOperatorDemo {
    public static void main(String[] args) {
        int num = 16;      // Binary: 0000 0000 0000 0000 0000 0000 0001 0000
        int negNum = -16;  // Binary: 1111 1111 1111 1111 1111 1111 1111 0000

        // 1. Left Shift (<<): Multiplies by 2^n
        int leftShift = num << 2; // 16 * (2^2) = 64
        System.out.println("16 << 2 = " + leftShift);

        // 2. Signed Right Shift (>>): Divides by 2^n (keeps sign)
        int rightShift = num >> 2; // 16 / (2^2) = 4
        int negRightShift = negNum >> 2; // -16 / (2^2) = -4
        System.out.println("16 >> 2 = " + rightShift);
        System.out.println("-16 >> 2 = " + negRightShift);

        // 3. Unsigned Right Shift (>>>): Fills leading bits with 0
        int unsignedRightShift = negNum >>> 2; // Turns negative into a large positive number
        System.out.println("-16 >>> 2 = " + unsignedRightShift);
    }
}