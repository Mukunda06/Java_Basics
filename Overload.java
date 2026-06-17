public class Overload {

    void display(String s) {
        System.out.println("String value: " + s);
    }
    void display(int n) {
        System.out.println("Integer value: " + n);
    }
    public static void main(String[] args) {
        Overload obj = new Overload();
        obj.display("Hello, World!");
        obj.display(42);
    }
}