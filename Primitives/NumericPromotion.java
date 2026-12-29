public class NumericPromotion {
    public static void main(String[] args) {
        byte a = 10;
        byte b = 20;

        int ans = a + b;
        System.out.println(ans);

        byte value1 = 30; // byte -> int (conversion happens)
        int value2 = 5; // int

        int result = value1 + value2; // int + int -> int
        System.out.println(result);

        short x = 45;
        byte y = 3;
        int z = x + y;
        System.out.println(z);

        char ch = 'A'; // 65 char -> int -> 65
        byte newOne = 2; // byte -> int

        int resultOfChar = ch + newOne; // int + int
        System.out.println(resultOfChar); // 67

        // byte ans = a + b;
        // a -> operand
        // + -> operator
        // b -> operand

        long myValue1 = 4567L;
        double myValue2 = 10.00;

        double myResult = myValue1 + myValue2;
        System.out.println(myResult);

        byte urValue1 = 23; // int
        double urValue2 = 45.10; // double

        // int , double => double
        double urResult = urValue1 + urValue2;
        System.out.println(urResult);

        int exceedValue1 = 2_000_000_000; // 2 lit
        int exceedValue2 = 2_000_000_000; // 1 lit

        // 4_294_967_294 // max capacity of integer // 2 lit

        long exccedResult = (long) exceedValue1 + exceedValue2;
        System.out.println("exccedResult : " + exccedResult);
    }
}

/*
 * Numeric Promotion
 * chain =>
 * byte -> short -> char (like-numeric ) -> int -> long -> float -> double
 * 
 * byte -> short -> char (like-numeric ) => int
 * int -> long -> float -> double
 * 1 2 3 4
 */