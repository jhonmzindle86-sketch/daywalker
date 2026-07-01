package fileName;

public class Car {
    String model ;
    String colour ;
    
    Car(String model, String colour){
        this.model = model;
        this.colour = colour;
    }

    void drive(){
        System.out.println ("you drive the" + this.colour + " " + this.model);
    }
    void start(){
        System.out.println ("you start the engine");
    }
    
    void stop(){
        System.out.println("you stop the engine");
    }
}
