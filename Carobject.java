class Car {
    String model;
    double price;

    Car(String model, double price) {
        this.model = model;
        this.price = price;
    }
}

class Demo {
    Car createCar() {
        Car c = new Car("Toyota", 1200000);
        return c;
    }
}

public class Carobject {
    public static void main(String[] args) {
        Demo d = new Demo();

        Car c1 = d.createCar();

        System.out.println("Car Model: " + c1.model);
        System.out.println("Price: " + c1.price);
    }
}

