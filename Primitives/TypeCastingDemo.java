public class TypeCastingDemo {
    public static void main(String[] args) {
        // *byte - short - int - long - float - double
        // (dataType)
        // small datatype to big datatype -> Widening -> implicite => java does
        // automatically
        int value1 = 100;
        double ans = value1;

        System.out.println("int: " + value1); // int: 100
        System.out.println("double: " + ans); // double: 100.0

        // big datatype to small datatype -> narrowing -> Explicite => coder -> manually

        double percentage = 98.99;
        int result = (int) percentage;
        System.out.println("result is: " + result);

        byte a = 127;
        a = (byte)(a + 1);
        System.out.println(a); // -128
    }
}
