public class UseOfStaticVariableAndMethod {
    static int count = 0;

    public static int incrementAndGetCount() {
        count++;
        return count;
    }
    public static void main(String[] args) {
        int currentCount = UseOfStaticVariableAndMethod.incrementAndGetCount();
        System.out.println("Current count: " + currentCount); 

        int nextCount = UseOfStaticVariableAndMethod .incrementAndGetCount();
        System.out.println("Next count: " + nextCount); 
    }
}
