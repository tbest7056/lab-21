public class Car {
    String brand;
    int speed;
    public void showSpeedStatus() {
        if (speed > 100) {
            System.out.println(brand + ": speeding");
        } else {
            System.out.println(brand + ": safe speed");
        }
    }
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.brand = "toyota";
        c1.speed = 120;
        Car c2 = new Car();
        c2.brand = "bmw";
        c2.speed = 80;
        c1.showSpeedStatus();
        c2.showSpeedStatus();
    }
}