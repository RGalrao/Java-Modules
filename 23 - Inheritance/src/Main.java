public class Main {
    public static void main(String[] args){
        //When one Class INHERITS the attributes of another Class
        // Child <- Parent
        // Child extends Parent

        Dog dog = new Dog();
        Cat cat = new Cat();

        // we can check if dog and cat isAlive and if they eat as they are CHILDREN from the Animal Class
        System.out.println(dog.isAlive);
        System.out.println(cat.isAlive);
        dog.eat();
        cat.eat();

        //they 'speak different languages' and have different number of lives as they have their unique attributes
        System.out.println(dog.lives);
        System.out.println(cat.lives);

        dog.speak();
        cat.speak();

    }
}