public class Car {

    String model;
    int year;
    Engine engine; // Class Engine part of the Class Car

    Car(String model, int year, String engineType){
        this.model = model;
        this.year = year;
        this.engine = new Engine(engineType);
    }

    void start(){
        this.engine.start(); // to print the start of the engine
        System.out.println("The " + this.model + " is now running.");
    }
}
