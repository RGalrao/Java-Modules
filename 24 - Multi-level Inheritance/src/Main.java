public class Main {
    public static void main(String[] args){
        // Child <- Parent <- Grand Parent

        Dog dog = new Dog();
        Cat cat = new Cat();
        Plant plant = new Plant();

        //dog, cat and plant - isAlive as they are GRANDCHILDREN from the ORGANISM Class
        System.out.println(dog.isAlive);
        System.out.println(cat.isAlive);
        System.out.println(plant.isAlive);

        // bc they are children of Animal:
        dog.eat();
        cat.eat();

        //they 'speak different languages' and have different number of lives as they have their unique attributes
        System.out.println(dog.lives);
        System.out.println(cat.lives);

        dog.speak();
        cat.speak();

        plant.photosyntesis(); // unique atribute
        // dog.photosintesis() - throws error as they do not share the method


    }
}