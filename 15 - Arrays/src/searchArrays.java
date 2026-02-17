public class searchArrays {
    public static void main(String[] args){

        // INT ARRAY SEARCH:
        int[] numbers = {5,6,4,1,2,3};
        int target = 5;
        boolean isFound = false;

        //linear search;
        for (int i = 0; i < numbers.length; i++){
            if (target == numbers[i]){ // !!!!!
                System.out.printf("Element '%d' found at index: %d\n", target, i);
                isFound = true;
                break; // as we do not need to keep going
            }
        }
        if (!isFound){ // if isFouns is not true
            System.out.printf("There is no '%d' in the array\n", target);
        }



        //STRING ARRAY SEARCH:
        String[] fruits = {"apple","banana","mango"};
        String target2 = "banana";
        boolean isFound2 = false;

        //linear search;
        for (int i = 0; i < fruits.length; i++){
            if (fruits[i].equals(target2)){ // !!!!!
                System.out.printf("Element '%s' found at index: %d",target2, i);
                isFound2 = true;
                break; // as we do not need to keep going
            }
        }
        if (!isFound2){ // if isFouns is not true
            System.out.printf("There is no '%s' in the array\n", target2);
        }
    }
}
