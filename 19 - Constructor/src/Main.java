public class Main {
    public static void main(String[] args){

        Student student1 = new Student("Rodrigo", 28, 85.5);
        Student student2 = new Student("Débora", 28, 95.5);

        //to access attributes:
        System.out.println(student1.name);
        System.out.println(student2.name);

        //tu use methods:
        student1.study();
        student2.study();


    }
}
