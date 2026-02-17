public class Main{
    public static void main(String[] args){

        // super keyword refers to the parent class = super class
        // child class = subclass
        // super = parent
        // super is used in constructors and method overriding (next topic)

        Person person = new Person("Tom", "Riddle");
        Student student = new Student( "Harry","Potter", 80.5);
        Employee employee = new Employee("Rubeus", "Hagrid", 50000);

        System.out.println(person.firstName + " " + person.lastName);
        System.out.println(student.firstName + " " + student.lastName);
        System.out.println(employee.firstName + " " + employee.lastName);

        System.out.println();

        person.showName();
        student.showGrade();
        employee.showSalary();


    }
}