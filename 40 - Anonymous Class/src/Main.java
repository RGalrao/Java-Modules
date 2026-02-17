public class Main {
    public static void main(String[] args){

        // Anonymous Classes
        // a class that does not have a name. Cannot be reused
        // often used for one time use ( TimerTask, Runnable, callbacks)

        Dog dog1 = new Dog();

        Dog dog2 = new Dog(){ //anonymous class
          @Override
          void speak(){
              System.out.println("Scooby goes  *RUHRAH");
          }
        };

        dog1.speak();
        dog2.speak();


    }
}
