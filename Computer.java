class Computer {
    static class Specification {
        String processor;
        int ram;
        int storage;
        Specification(String processor, int ram, int storage) {
            this.processor = processor;
            this.ram = ram;
            this.storage = storage;
        }
        void display() {
            System.out.println("Hardware Configuration Details");
            System.out.println("Processor : " + processor);
            System.out.println("RAM       : " + ram + " GB");
            System.out.println("Storage   : " + storage + " GB");
        }
    }
    public static void main(String[] args) {
        Specification s = new Specification("Intel Core i5", 8, 512);
        s.display();
    }
}







