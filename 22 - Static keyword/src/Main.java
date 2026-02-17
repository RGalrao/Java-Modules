public class Main {
    public static void main(String[] args){

        Friend f1 = new Friend("André");
        Friend f2 = new Friend("Debby");
        Friend f3 = new Friend("Mamã");

        // shows how many friends you have
        System.out.println("\n" + Friend.numFriends);

        //to use methods
        Friend.showFriends();

        // we always use the CLASS NAME instead of the identifier name(f1/f2/f3)
        // we do it to inform that the variables and methods are static (bellong to the class)

    }
}