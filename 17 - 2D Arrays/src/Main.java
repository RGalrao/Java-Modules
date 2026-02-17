public class Main {

    public static void main(String[] args){

        // 2D ARRAYS IS AN ARRAY WHERE EACH ELEMENT IS A ARRAY
        // MATRIX OF DATA

        // String[] fruits = {"apple", "orange", "banana"};
        // String[] vegetables = {"potato", "onion", "carrot"};
        // String[] meats = {"chicken", "pork", "beef", "fish"};
        // to combine them:
        // String[][] groceries = {fruits, vegetables, meats};
        // Same as:
        String[][] groceries = {
                {"apple", "orange", "banana"},
                {"potato", "onion", "carrot"},
                {"chicken", "pork", "beef", "fish"}
        };

        //to access/replace:      [row][col]
        System.out.println(groceries[0][0]); // apple
        groceries[0][0] = "grape"; // changes apple to grape
        System.out.println(groceries[1][2]);// carrot

        //to display elements:
        for (String[] foods : groceries){ //prints rows
            for (String food : foods){ // prints cols
                System.out.print(food + " ");
            }
            System.out.println();
        }


        //PHONE LAYOUT
        char[][] phone = {
                {'1','2','3'},
                {'4','5','6'},
                {'7','8','9'},
                {'*','0','#'}
        };

    }
}
