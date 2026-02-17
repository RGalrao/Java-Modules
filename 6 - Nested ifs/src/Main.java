public class Main {
    public static void main (String[] args){

        boolean isStudent = false;
        boolean isSenior = true;
        double price = 9.99;

        if(isStudent){
            if (isSenior){
                System.out.println("Student: 10% discount");
                System.out.println("Senior: 20% discount");
                price *= 0.7;
            }
            else {
                System.out.println("Student: 10% discount");
                price *= 0.9;
            }
        }
        else {
            System.out.println("Senior: 20% discount");
            price *= 0.8;
        }
        System.out.printf("The price of the ticket is €%.2f",price);
    }
}