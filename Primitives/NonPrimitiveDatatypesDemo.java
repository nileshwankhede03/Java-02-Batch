public class NonPrimitiveDatatypesDemo {
    public static void main(String[] args) {
        // String, Array, Class, Object, Interface, Enum

        // Primitive datatypes hold actual value
        // Non-Primitive datatypes hold reference (address).

        // Array Problem
        // 5 students // problem
        int studentMarks1 = 86;
        int studentMarks2 = 98;
        int studentMarks3 = 45;
        int studentMarks4 = 39;
        int studentMarks5 = 99;

        // Array (Problem solved) // [] - subscript operator
        // syntax -> dataType[] arrayName = {values with comma seperated};
        int[] arr = { 86, 98, 45, 39, 99 };
        // Array indexing starts with 0 always -> index means where it actually resides
        // { 86, 98, 45, 39, 99 };
        //    0  1   2   3   4

        int thirdStudent = arr[2];
        System.out.println(thirdStudent); // 45

        int lastMarks = arr[4];
        System.out.println(lastMarks); // 99

        int size = arr.length;
        System.out.println(size); // 5  // size - 1

        int age = 20;
        System.out.println("Primitive datatype (Actual value): "+age);
        System.out.println("Non - Primitive datatype (reference): "+ arr); // [I@2b2fa4f7

    }
}
