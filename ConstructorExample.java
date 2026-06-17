public class ConstructorExample {
    int x;

    public ConstructorExample() {
        x = 10; 
        System.out.println("No-Argument Constructor called. Default value x = " + x);
    }

    public ConstructorExample(int val) {
        x = val;
        System.out.println("Parameterized Constructor called. Value x = " + x);
    }

    public static void main(String[] args) {
        ConstructorExample obj1 = new ConstructorExample();

        ConstructorExample obj2 = new ConstructorExample(50);
    }
}

