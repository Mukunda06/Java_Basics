class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Demo {
    Student createStudent() {
        Student s = new Student(101, "Rahul");
        return s;
    }
}

public class Studentobject {
    public static void main(String[] args) {
        Demo d = new Demo();

        Student s1 = d.createStudent();

        System.out.println("Student ID: " + s1.id);
        System.out.println("Student Name: " + s1.name);
    }
}
