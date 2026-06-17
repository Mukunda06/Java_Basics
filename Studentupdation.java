class Student {
    int marks;

    Student(int marks) {
        this.marks = marks;
    }
}

class Demo {
    void updateMarks(Student s) {
        s.marks = 95;
    }
}

public class Studentupdation {
    public static void main(String[] args) {
        Student s1 = new Student(80);

        Demo d = new Demo();

        System.out.println("Before Update: " + s1.marks);

        d.updateMarks(s1);

        System.out.println("After Update: " + s1.marks);
    }
}


