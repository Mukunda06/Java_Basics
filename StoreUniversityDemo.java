class Store {
    static class Product {
        String productName;
        double price;
        Product(String productName, double price) {
            this.productName = productName;
            this.price = price;
        }
        void displayProduct() {
            System.out.println("Product Name: " + productName);
            System.out.println("Price: " + price);
        }
    }
}
class University {
    static class Department {
        String deptName;
        int deptId;
        Department(String deptName, int deptId) {
            this.deptName = deptName;
            this.deptId = deptId;
        }
        void displayDepartment() {
            System.out.println("Department Name: " + deptName);
            System.out.println("Department ID: " + deptId);
        }
    }
}
public class StoreUniversityDemo {
    public static void main(String[] args) {
        Store.Product p = new Store.Product("Laptop", 55000);
        University.Department d = new University.Department("Computer Science", 101);
        System.out.println("Store Details:");
        p.displayProduct();
        System.out.println("\nUniversity Details:");
        d.displayDepartment();
    }
}

