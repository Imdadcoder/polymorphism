package polymorphism;

public class Race {
    public static void main(String[] args){
        Vehicle v1 = new Bike();
        v1.start();
        v1.shiftGear();

        System.out.println("---------------------------------------");

        Vehicle v2 = new Car();
        v2.shiftGear();
    }
}
