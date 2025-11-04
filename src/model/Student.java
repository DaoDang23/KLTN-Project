package model;

/**
 * Kế thừa từ lớp Person.
 */
public class Student extends Person {
    private String studentId;

    /**
     * Khởi tạo đối tượng Student.
     *
     * @param studentId mã số sinh viên
     * @param fullName họ và tên sinh viên
     * @param email email của sinh viên
     */
    public Student(String studentId, String fullName, String email) {
        super(fullName, email);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    @Override
    public String toString() {
        return String.format("Student[ID: %s, %s]", studentId, super.toString());
    }
}
