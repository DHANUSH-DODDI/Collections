package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentCollectionRunner {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<Student>();
        students.add(new Student("dhanush",111));
        students.add(new Student("hello",332));
        students.add(new Student("alex",233));


        //System.out.println(students);

        Collections.sort(students);
        for(Student s : students) {
            System.out.println(s.getId() + " - " + s.getName());
        }
    }
}
