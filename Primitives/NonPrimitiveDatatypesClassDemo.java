// Class (Non-Primitive)

// class (keyword) , {} opening/closing curly braces , ; semicolon 
// syntax : 
// class ClassName{

// }

class Car {
    String name;
    int average;

    Car(String nm, int avg) {
        this.name = nm;
        this.average = avg;
    }

    void displayInformation() {
        System.out.println("Name of car      " + name);
        System.out.println("Average of car   " + average);
    }
}

public class NonPrimitiveDatatypesClassDemo {
    public static void main(String[] args) {
        Car obj = new Car("Audi", 10);

        // System.out.println(obj); // Car@1dbd16a6 (reference variable)

        obj.displayInformation(); // method call

    }
}