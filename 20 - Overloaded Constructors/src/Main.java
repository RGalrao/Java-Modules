public class Main {
    public static void main(String[] args){

        // create objects with different attributes using the constructor
        User user1 = new User();
        User user2 = new User("Bombs");
        User user3 = new User("sexy-bomba", "bomb@g.com");
        User user4 = new User("biri", "sens@g.com",28);

        // to access attributes:
        System.out.println(user1.username);
        System.out.println(user2.username);
        System.out.println(user3.email);
        System.out.println(user4.age);
        System.out.println(user1.username);

        // to use methods;
        user1.checkDetails();
        user2.checkDetails();
        user3.checkDetails();
        user4.checkDetails();

    }
}
