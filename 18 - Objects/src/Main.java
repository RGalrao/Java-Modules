public class Main {
    public static void main(String[] args){

        // we create a new car
        Car car = new Car();

        //to access its attributes:
        System.out.println("To check the car brand: " + car.brand);
        System.out.println("To check the car model: " + car.model);
        System.out.println("To check the car year: " + car.year);
        System.out.printf("To check the car price: %,.2f \n", car.price);
        System.out.println("To check if the car is running: " + car.isRunning + "\n");

        //to change the value of an attribute
        car.price = 269000.00;
        System.out.printf("Check the new car price: %,.2f\n", car.price);

        System.out.println("\n--------------\n");
        //to use methods:
        car.start();
        System.out.println("Is the car running? - " + car.isRunning);//changed the value in the method

        car.drive();

        car.turnOff();
        System.out.println("Is the car running? - " + car.isRunning);//changed the value in the method

        System.out.println("\n--------------\n");
        //if we try to create another car using the same class, it will create another car with the same attributes
        Car car2 = new Car();

        System.out.println("--- car2 ---");
        System.out.println("To check the car brand: " + car2.brand);
        System.out.println("To check the car model: " + car2.model);
        System.out.println("To check the car year: " + car2.year);
        System.out.printf("To check the car price: %,.2f \n", car2.price);
        System.out.println("To check if the car is running: " + car2.isRunning + "\n");

    }
}
