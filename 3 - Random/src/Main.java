import java.util.Random;


public class Main {
    public static void main(String[] args) {

        Random random = new Random();

        int nrGrande;
        nrGrande = random.nextInt(); // nr gigante
        System.out.println(nrGrande);


        int nrPeq;
        nrPeq = random.nextInt(1, 11); // entre 1 e 10 (o fim nao entra)
        System.out.println(nrPeq);


        double nrDec;
        nrDec = random.nextDouble(); // nrs decimais entre 0 e 1
        System.out.println(nrDec);


        boolean caraCoroa;
        caraCoroa = random.nextBoolean(); // true or false

        if (caraCoroa) {System.out.println("Cara");} // if true
        else {System.out.println("Coroa");} // if false
    }
}
