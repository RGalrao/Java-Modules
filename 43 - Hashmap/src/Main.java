import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        // HashMap = A data Structure that stores key-value pairs
        // KEYS HAVE TO BE UNIQUE but values can be duplicated
        // Does not maintain any order but is memory efficient
        // HashMap<Key, Value>

        HashMap<String, Double> map = new HashMap<>();

        map.put("Apple", 0.50);
        map.put("Orange", 0.75);
        map.put("Banana", 0.25);
        map.put("Coconut", 1.00);
        map.put("Mango", 1.25);


        System.out.println(map);
        System.out.println();

        // to remove a key
        map.remove("Apple");
        System.out.println(map);
        System.out.println();

        // to get the value of a key
        System.out.println(map.get("Banana"));
        System.out.println();

        //check if key/value exist
        System.out.println(map.containsKey("Coconut"));
        System.out.println();


        // in an if
        if (map.containsKey("Pear")){
            System.out.println(map.get("Pear"));
        }
        else {
            System.out.println("Key not found.");
        }
        System.out.println();


        // check if contains the value
        System.out.println(map.containsValue(1.00));
        System.out.println();

        // check the size of the hashmap
        System.out.println(map.size());
        System.out.println();


        //
        for (String key : map.keySet()){
            System.out.println(key + " : €" + map.get(key));
        }

    }
}
