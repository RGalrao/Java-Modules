import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args){
        // A resizeable array that stores OBJECTS (autoboxing)
        // Arrays are fixed in size, however ARRAYLISTS can change

        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(3);
        list1.add(1);
        list1.add(2);
        System.out.println(list1);

        ArrayList<Double> list2 = new ArrayList<>();
        list2.add(3.22);
        list2.add(1.6);
        list2.add(2.9);
        System.out.println(list2);

        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Banana");
        System.out.println(fruits);

        // to remove an object
        fruits.remove(1);
        System.out.println(fruits);

        // to replace an object
        fruits.set(0, "Pineapple");
        System.out.println(fruits);

        // to get an element at a certain index
        System.out.println(fruits.get(1));

        // to get the size of the arraylist
        System.out.println(fruits.size());

        // to sort the arraylist
        //need to import the collections framework
        Collections.sort(fruits); // alphabetical
        System.out.println(fruits);


        // enhanced for loop to iterate through the arraylist

        for (String fruit : fruits){
            System.out.println(fruit);
        }
    }
}
