public class Main {
    public static void main(String[] args){
        // allow primitive values (int, char, double, boolean) to be used as objects
        // Generally we do not wrap primitives, unless you need an object.
        // Allows use of Collection Framework and static Utility Methods.

        //depreciated way:
        // Integer a = new Integer(123);
        // Double b = new Double(3.14);
        // Character c = new Character ('$');
        // Boolean d = new Boolean (true);


        //autoboxing
        Integer a = 123;
        Double b = 3.14;
        Character c = '$';
        Boolean d = true;

        // unboxing - bring it back to primitive value
        int x = a;
        double y = b;
        char z = c;
        boolean w = d;


        // Some utility methods:
        //Convert to String

        String e = Integer.toString(123);
        String f = Double.toString(3.14);
        String g = Character.toString('$');
        String h = Boolean.toString(false);

        String i = e+f+g+h;
        System.out.println(i);

        //Parsing (convert string to primitive data type)

        int j = Integer.parseInt("123");
        double k = Double.parseDouble("3.14");
        // chars do not have a parse method
        // with any string, who have bult in methods;
        char l = "Pizza".charAt(0);
        boolean m = Boolean.parseBoolean("true");


        // to verify user input
        char letter = 'b';
        System.out.println(Character.isLetter(letter)); //check if it is a letter

        // chack if uppercase
        System.out.println(Character.isUpperCase(letter));

    }
}
