public class Main {
    public static void main(String[] args){

        // Represents a part of relationship between objects
        // Allows complex objects to be constructed from smaller objects

        Car car = new Car("Ferrari", 2025, "V12");

        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.engine); // prints a Hash code.
        System.out.println(car.engine.type); //object in an object

        car.start();


        // Se apagarmos o Car object, tambem apagamos o Engine, pois o Engine é objeto do Car
    }
}
