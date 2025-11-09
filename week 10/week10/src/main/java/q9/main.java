package q9;

class Vehicle {
    void run() {
        System.out.println("The vehicle is running");
    }
}
class Bike extends Vehicle {
    @Override
    void run() {
        System.out.println("The bike is running smoothly");
    }
}
class Car extends Vehicle {
    @Override
    void run() {
        System.out.println("The car is running fast");
    }
}
public class main {
    public static void main(String[] args) {
        Vehicle v;  

        v = new Bike();  
        v.run();         

        v = new Car();   
        v.run();         
    }
}
