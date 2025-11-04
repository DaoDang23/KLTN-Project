package model;

/**
 * Kế thừa từ lớp Person và bổ sung thuộc tính mã giảng viên cùng chức danh.
 */
public class Teacher extends Person {
    private String teacherId;
    private String title;

    /**
     * Khởi tạo đối tượng Teacher.
     *
     * @param teacherId mã giảng viên
     * @param fullName họ và tên giảng viên
     * @param email email giảng viên
     * @param title chức danh học thuật
     */
    public Teacher(String teacherId, String fullName, String email, String title) {
        super(fullName, email);
        this.teacherId = teacherId;
        this.title = title;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return String.format("Teacher[ID: %s, Title: %s, %s]", teacherId, title, super.toString());
    }
}
