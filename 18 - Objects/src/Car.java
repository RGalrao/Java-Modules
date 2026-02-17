public class Car {
    // Objects are entities that hold data and can preform actions
    // (Reference data types)

    // a 'class' serves as a 'blueprint' to create objects

    // START BY ASSIGNING THE ATTRIBUTES

    String brand = "Ferrari";
    String model = "Roma";
    int year = 2025;
    double price = 250000.00;
    boolean isRunning = false;

    void start(){
        isRunning = true;
        System.out.println("You turned on the car.");
    }
    void turnOff(){
        isRunning = false;
        System.out.println("You turned off the car.");
    }
    void drive(){
        isRunning = true;
        System.out.println("\nYou are driving the " + brand + ".\n");
    }


}
