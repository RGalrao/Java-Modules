public class Main {
    public static void main(String[] args){
        // overloaded methods share the same name but different parameters
        // method signature = methods name + parameters
        // method signature MUST BE UNIQUE

        System.out.println(addMe(1,2));
        System.out.println(addMe(1,2,3));
        System.out.println(addMe(1,2,3,4));

        String pizza = makePizza("flat bread", "mozzarella", "Mushrooms");
        System.out.println(pizza);


    }
    static double addMe (double a, double b) {
        return a + b;
    }
    static double addMe (double a, double b, double c) {
        return a + b + c;
    }
    static double addMe (double a, double b, double c, double d) {
        return a + b + c + d;
    }

    static String makePizza (String bread){
        return bread + " Pizza";
    }
    static String makePizza (String bread, String cheese){
        return cheese + " " + bread + " Pizza";
    }
    static String makePizza (String bread, String cheese, String topping){//a ordem tem de ser igual á inserida mas pode ser usada diferente
        return topping + " " + cheese + " " + bread + " Pizza";
    }
}
