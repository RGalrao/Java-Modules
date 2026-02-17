public class Main {
    public static void main(String[] args){

        Car car1 = new Car("Ferrari","red");
        Car car2 = new Car("Lamborghini","orange");
        Car car3 = new Car("Bugatti","blue");

        // to create an array of objects:
        // 1 - define the data type (Object)
        // 2 - define the array name

        // to create an empty array
        // - use new key word + datatype of Car and size[]
        Car[] futureCars = new Car[3];

        // to create an array with objects already created:
        Car[] carsIdentified = {car1, car2, car3};


        // to create ANONYMOUS OBJECTS
        // objects without unique identifier
        Car[] cars = {
                    new Car("Ford","black"),
                    new Car("Fiat","white"),
                    new Car("Renault","grey"),
        };


        //for (int i = 0; i < cars.length; i++) {
        //    cars[i].drive();
        //}
        //enhanced for loop (RECOMMENDED)
    // for (data type nickname : arrayName)
        for (Car car : cars) {
            car.color = "yellow"; // changing the color for all the cars in the loop
            System.out.println(car.color + " " + car.model);
            car.drive();
        }
        System.out.println();
        for (Car car : carsIdentified) {
            car.drive();
        }
    }
}
