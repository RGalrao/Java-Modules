public class Fish extends Animal{

    @Override // we use override to infor that is a reusable method and to check for possible errors (misspell)
    void move(){
        System.out.println("The animal is swimming");
    }
}
