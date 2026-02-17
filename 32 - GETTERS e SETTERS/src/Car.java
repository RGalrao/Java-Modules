public class Car {
    private String model;
    private String color;
    private int price;
    // private so that the attributes cannot be changed after creation of the object

    Car(String model, String color, int price){
        this.model = model;
        this.color = color;
        this.price = price;
    }

    //GETTERS
    String getModel(){
        return this.model;
    }
    String getColor(){
        return this.color;
    }
    int getPrice(){
        return this.price;
    }
    String getPriceSymbol(){
        return "€" + this.price;
    }

    //SETTERS
    void setColor(String color){
        this.color = color;
    }
    void setPrice(int price){
        this.price = price;
    }

}
