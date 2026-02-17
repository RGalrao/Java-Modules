public class Main {
    public static void main(String[] args){
        // block of reusable code

        String name = "Rodrigo";
        String lastName = "Galrão";
        int age = 28;

        happyBirthday(name, age);

        System.out.println(square(3)); // we can use it here in sout as it is a return method

        System.out.println(getFullName(name, lastName));

        if (ageCheck(age)){
            System.out.println("You are 18+");
        }
        else {
            System.out.println("You are 18-");
        }
    }

    //methods:
    static void happyBirthday(String name, int age){
        System.out.printf("happy birthday to you %s, you are now %d.\n", name, age);
    }

    static double square(double number){
        return number * number;
    }

    static String getFullName(String name, String lastName){
        return name + " " + lastName;
    }

    static boolean ageCheck(int age) {
        if (age >= 18) {return true;}
        else {return false;}
    }
}
