class Product {
    String productName;
    double price;

    Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }
}

class Demo {
    Product createProduct() {
        Product p = new Product("Laptop", 65000);
        return p;
    }
}

public class Productobject {
    public static void main(String[] args) {
        Demo d = new Demo();

        Product p1 = d.createProduct();

        System.out.println("Product Name: " + p1.productName);
        System.out.println("Price: " + p1.price);
    }
}


