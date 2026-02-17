public class Main {
    public static void main(String[] args){

        // Help protect object data and add rules to access and modify them.
        // GETTERS - make a field readable
        // SETTERS - make a field writeable or editable

        Car car = new Car("Ferrari", "Red", 250000);

        System.out.println(car.getColor() + " " + car.getModel() + " " + car.getPrice());

        car.setColor("Yellow");
        car.setPrice(350000);

        System.out.println(car.getColor() + " " + car.getModel() + " " + car.getPrice());

    }
}
