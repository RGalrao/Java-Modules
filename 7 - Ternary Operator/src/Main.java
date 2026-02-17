public class Main {
    public static void main(String[] args){
        // variable = (condition) ? "ifTrue" : "ifFalse";

        int score = 80;
        String passFail = (score >= 60) ? "PASS" : "FAIL";
        System.out.printf("With %d, you: %s.",score, passFail);

        int nr = 5;
        String evenOdd = (nr % 2 == 0) ? "Even" : "Odd";
        System.out.printf("\n\nThe number %d is %s.", nr, evenOdd);

        int hour = 17;
        String amPm = (hour > 12) ? "AM" : "PM";
        System.out.printf("\n\nIts currently %s", amPm);

        int income = 50000;
        double taxRate = (income >= 60000) ? 0.25 : 0.20;
        System.out.printf("\n\nYour tax rate is %.2f", taxRate);
    }
}
