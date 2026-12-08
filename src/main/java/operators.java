
public class operatorsfit {
    public static void main(String[] args) {

        int a = 10, b = 5;

        // 1. Arithmetic Operators
        System.out.println("----- Arithmetic Operators -----");
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // 2. Relational Operators
        System.out.println("\n----- Relational Operators -----");
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));

        // 3. Logical Operators
        System.out.println("\n----- Logical Operators -----");
        System.out.println("AND: " + (a > 5 && b < 10));
        System.out.println("OR: " + (a > 15 || b < 10));
        System.out.println("NOT: " + !(a > b));

        // 4. Assignment Operators
        System.out.println("\n----- Assignment Operators -----");
        int c = 10;
        c += 5;
        System.out.println("c += 5: " + c);
        c -= 3;
        System.out.println("c -= 3: " + c);
        c *= 2;
        System.out.println("c *= 2: " + c);
        c /= 4;
        System.out.println("c /= 4: " + c);
        c %= 3;
        System.out.println("c %= 3: " + c);

        // 5. Unary Operators
        System.out.println("\n----- Unary Operators -----");
        int x = 5;
        System.out.println("Unary Plus: " + (+x));
        System.out.println("Unary Minus: " + (-x));
        System.out.println("Increment: " + (++x));
        System.out.println("Decrement: " + (--x));
        System.out.println("Logical NOT: " + (!(a > b)));

        // 6. Bitwise Operators
        System.out.println("\n----- Bitwise Operators -----");
        System.out.println("Bitwise AND: " + (a & b));
        System.out.println("Bitwise OR: " + (a | b));
        System.out.println("Bitwise XOR: " + (a ^ b));
        System.out.println("Bitwise Complement: " + (~a));

        // 7. Shift Operators
        System.out.println("\n----- Shift Operators -----");
        System.out.println("Left Shift: " + (a << 2));
        System.out.println("Right Shift: " + (a >> 2));
        System.out.println("Unsigned Right Shift: " + (a >>> 2));

        // 8. Ternary Operator
        System.out.println("\n----- Ternary Operator -----");
        String result = (a > b) ? "A is greater" : "B is greater";
        System.out.println(result);

        // 9. instanceof Operator
        System.out.println("\n----- instanceof Operator -----");
        String str = "Java";
        System.out.println(str instanceof String);
    }
}
