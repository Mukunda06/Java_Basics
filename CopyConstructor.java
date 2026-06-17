public class CopyConstructor {
    int x;

    public CopyConstructor(int a) {
        x = a;
    }

    public CopyConstructor(CopyConstructor obj) {
        x = obj.x;
    }

    public static void main(String[] args) {
        CopyConstructor c1 = new CopyConstructor(50);
        CopyConstructor c2 = new CopyConstructor(c1);

        System.out.println("Copied Value: " + c2.x);
    }
}
