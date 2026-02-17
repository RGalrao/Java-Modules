public class Main {
    public static void main(String[] args){

        // A concept where you can write a class interface or method and its compatible with different data types
        // <T, U> type parameter (placeholder that gets replaced with a real type)
        // <String/Integer/Boolean> type argument (specifies the type)


        Box<Integer> box = new Box<>();
        box.setItem(235);
        System.out.println(box.getItem());


        Box<String> box2 = new Box<>();
        box2.setItem("banana");
        System.out.println(box2.getItem());


        Box<Double> box3 = new Box<>();
        box3.setItem(2.5);
        System.out.println(box3.getItem());

        System.out.println("\n\n");

        Product<String, Double> product1 = new Product<>("Apple", 0.50);
        System.out.println(product1.getItem());
        System.out.println(product1.getPrice());

        Product<String, Integer> product2 = new Product<>("Ticket", 5);
        System.out.println(product2.getItem());
        System.out.println(product2.getPrice());

    }
}
