public class Main{
    public static void main(String[] args){

        //Polymorphism = Many Shapes
        // Objects can identify as other objects

        Car car = new Car();
        Bike bike = new Bike();
        Boat boat = new Boat();

        Veichle[] veichles = {car, bike, boat};
        //car bike and boat identify as veichles

        for (Veichle veichle : veichles){
            veichle.go();
        }

    }
}