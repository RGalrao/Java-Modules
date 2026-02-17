public class Main {
    public static void main(String[] args){

    Car car = new Car("Ferrari", "Roma", 2025, "red");

    System.out.println(car);// prints a hash code (unique identifier)
    // if we override the toString() method it will show the details as we define it instead of the Hash Code

    }
}