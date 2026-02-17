public class Main {

    static int x = 3; //CLASS Scope

    public static void main (String[] args){

        int x = 1; // LOCAL Scope

        System.out.println(x); // if there was no x in this method, the print would be 3 from the x on the Class Scope
        printMe();
    }
    static void printMe(){
        int x = 2; //LOCAL Scope
        System.out.println(x);
    }
}