public class Main {
    public static void main(String[] args){
        // printf() - method to format output
        // %[flags][width][.precision][specifier-character]
        // com printf temos de usar \n para quebrar linha senao fica tudo seguido na mesma linha


        // [specifier-character] - s,c,d,f,b
        System.out.println("[specifier-character] - s,c,d,f,b");

        String name = "Rodrigo";
        char firstLetter = 'R';
        int age = 28;
        double height = 1.75;
        boolean isEmployed = true;

        System.out.printf("Hello %s \n", name); // %s para inserir uma String
        System.out.printf("%s starts with an %c \n",name, firstLetter); // %c para inserir um Char
        System.out.printf("Is %d years old \n", age); // %d para inserir um Int
        System.out.printf("Is %f m tall \n", height); // %f para inserir um Double
        System.out.printf("Employed: %b \n", isEmployed); // %b para inserir um Boolean
        System.out.printf("%s is %d years old and is %fm tall", name, age, height);



        // [.precision]
        // numero de casas decimais que queremos apresentar (MT util em preços)
        System.out.println("\n\n[.precision]");
        double p1 = 9.997673;
        double p2 = 100.58757;
        double p3 = -24.52587;

        System.out.printf("%.1f \n",p1);
        System.out.printf("%.2f \n",p2);
        System.out.printf("%.3f",p3);



        System.out.println("\n\n[flags]");
        double p4 = 100000000;
        // + = output a plus before positive numbers
        System.out.printf("%+.1f \n",p1);
        System.out.printf("%+.2f \n",p2);
        System.out.printf("%+.3f \n\n",p3);

        // , = comma grouping separator (per 1000)
        System.out.printf("%,.2f \n\n",p4);

        // ( = negative numbers are enclosed in ()
        System.out.printf("%(.2f \n",p3);
        System.out.printf("%(.2f \n\n",p2);

        // space = display a minus if negative, space if positive (to align)
        System.out.printf("% .1f \n",p1);
        System.out.printf("% .2f \n",p2);
        System.out.printf("% .3f \n",p3);



        System.out.println("\n\n[width]");
        int n1 = 1;
        int n2 = 12;
        int n3 = 123;
        int n4 = 1234;
        // 0 = zero padding ( ads 0s until numbers align with set nr of nrs
        System.out.printf("%04d \n", n1);
        System.out.printf("%04d \n", n2);
        System.out.printf("%04d \n", n3);
        System.out.printf("%04d \n", n4);

        // number = right justified padding ( same without the 0s, just spaces)
        System.out.printf("%4d \n", n1);
        System.out.printf("%4d \n", n2);
        System.out.printf("%4d \n", n3);
        System.out.printf("%4d \n", n4);

        // neg number = left justified padding
        System.out.printf("%-4d \n", n1);
        System.out.printf("%-4d \n", n2);
        System.out.printf("%-4d \n", n3);
        System.out.printf("%-4d \n", n4);

    }
}
