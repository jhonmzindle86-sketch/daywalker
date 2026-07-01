package fileName;

public class Main {
    public static void main(String[] args){
        
        Car car1 = new Car("mustang", "green");
        Car car2 = new Car("beatle", "blue");
        Car car3 = new Car("BB", "yellow");


        car1.isRunning = true;

        if (car1.isRunning == true){
            System.out.println("the car is running");
        } else {
            System.out.println("the car is not running");
        }
    }

}
