public class User {

    // attributes;
    String username;
    String email;
    int age;


    // constructors:

    // default constructor, no infos provided:
    User(){
        this.username = "Guest";
        this.email = "not provided";
        this. age = 0;
    }

    // constructor for one info (username)
    User(String username){
        this.username = username;
        this.email = "not provided";
        this. age = 0;
    }

    // constructor for 2 infos
    User(String username, String email){
        this.username = username;
        this.email = email;
        this.age = 0;
    }

    // constructor used when all infos are provided:
    User(String username, String email, int age){
        this.username = username;
        this.email = email;
        this.age = age;
    }

    public void checkDetails(){
        System.out.printf("Username: %s \nEmail: %s\nAge: %d\n\n", username, email, age);
    }

}
