public class Friend {
    static int numFriends;
    String name;

    Friend(String name){
        numFriends++;
        this.name = name;
    }

    static void showFriends(){
        System.out.println("you have " + numFriends + " friends!");
    }
}
