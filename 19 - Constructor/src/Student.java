public class Student {

    String name;
    int age;
    double grade;
    boolean isEnrolled;

    //setup the constructor
    Student(String name, int age, double grade){
    // this. - refers to the object we are working with
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.isEnrolled = true;
    }
    // create methods
    void study(){
        System.out.println( this.name + " is studying.");
    }
}
