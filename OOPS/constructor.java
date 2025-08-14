public class constructor {
    public static void main(String[] args) {
        Student s1 = new Student("raghav");
        s1.name = "raghav";
        s1.roll = 456;
        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;
    
        System.out.println(s1.name);
        Student s2 = new Student();
        Student s3 = new Student(s1);
        s1.marks[2] = 100;
        for (int i = 0; i < 3; i++) {
            System.out.println(s3.marks[i]);
        }
    }
}

class Student{
    String name;
    int roll;
    int marks[];

    Student(String name ){      //parameterized constructor
        marks = new int[3];
        this.name = name;
    }

    Student() {     //non-parameterized constructor
        marks = new int[3];
        System.out.println("constructor without parameters");
    }

    // copy constructor (shallow copy)
    // Student(Student s1) {
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.roll = s1.roll;
    // }

    //copy constructor (deep copy)
    Student(Student s1) {
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        for (int i = 0; i < marks.length; i++) {
            this.marks[i] = s1.marks[i];
            
        }
    }
}
