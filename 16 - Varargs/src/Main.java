public class Main {
    public static void main(String[] args) {
        //VARARGS allow methods to accept a varying number of arguments
        //avoid the need to create repeated code with OVERLOADED METHODS
        //java compiler will pack the arguments into an array using ellipsis(...)

        System.out.println(add(1,2,3,4,5));
        System.out.println(average(1,2,3,4,5,6,7,8,9,10));
    }
    static int add (int... numbers){
        int sum = 0;
        for (int number : numbers){
            sum += number;
        }
        return sum;
    }

    static double average(double... avgs){
        double sum = 0;

        if (avgs.length == 0){
            return 0;
        }// evita o erro NaN se nao houver argumentos

        for (double avg : avgs){
            sum += avg; // soma todas as averages
        }
        return sum / avgs.length; // divide o total sa soma pelo nr total de avreages existentes no array
    }
}
