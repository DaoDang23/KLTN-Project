import kltn.KLTN;
import kltn.ListSortable;
import model.Advisor;
import model.Person;
import model.Student;
import model.Teacher;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("SV01", "Nguyen Van A", "a@student.edu");
        Student s2 = new Student("SV02", "Tran Thi B", "b@student.edu");
        Student s3 = new Student("SV03", "Le Van C", "c@student.edu");

        Teacher t1 = new Teacher("GV01", "Dr. Hoang Minh", "hoang@univ.edu", "PhD");
        Advisor a1 = new Advisor("Pham Quang", "pham@company.com");

        ListSortable<KLTN<Student, Person>> list = new ListSortable<>();
        list.add(new KLTN<>(s1, t1, "AI for Traffic Prediction"));
        list.add(new KLTN<>(s2, a1, "Blockchain Security"));
        list.add(new KLTN<>(s3, t1, "Android App for Learning"));

        list.print();
    }
}
