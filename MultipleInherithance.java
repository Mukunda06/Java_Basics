class Person {
    void riding() {
        System.out.println("Person is riding a bike.");
    }
}

class Student extends Person {
    void study() {
        System.out.println("Student is studying.");
    }
}

class GraduateStudent extends Student {
    void research() {
        System.out.println("Graduate student is researching.");
    }
}
class Teacher extends GraduateStudent {
    void teach() {
        System.out.println("Teacher is teaching.");
    }
}

public class MultipleInherithance {
    public static void main(String[] args) {
        Teacher s = new Teacher();
        s.riding();
        s.study();
        s.research();
        s.teach();
    }
}
