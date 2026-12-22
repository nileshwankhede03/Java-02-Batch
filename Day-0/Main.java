
class Car {
    public String carName;
    public String mode;

    Car(String carName, String mode) {
        System.out.println("constructor called...");
        System.out.println("Inside constructor value of this keyword : " + this);
        this.carName = carName;
        this.mode = mode;
    }

    public void displayCarInformation() {
        System.out.println("car Name : " + carName);
        System.out.println("car mode : " + mode);
    }
}

public class Main {
    public static void main(String[] args) {
        // Car obj1 = new Car("BMW", "Manual");
        // Car obj2 = new Car("Ertiga", "Auto");

        Car obj3 = new Car("Nano", "Manual");
        System.out.println("value of ref variable of obj3 : " + obj3);
        obj3.displayCarInformation();
    }
}
// Inside constructor value of this keyword :       Car@1dbd16a6
// value of ref variable of obj3 :                  Car@1dbd16a6