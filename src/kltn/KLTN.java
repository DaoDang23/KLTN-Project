package kltn;

import model.Person;
import model.Student;

/**
 * Bao gồm thông tin sinh viên, người hướng dẫn và tên khóa luận.
 *
 * @param <T> kiểu đối tượng sinh viên (phải là Student)
 * @param <V> kiểu đối tượng người hướng dẫn (phải là Person)
 */
public class KLTN<T extends Student, V extends Person> implements Comparable<KLTN<T, V>> {
    private T student;
    private V supervisor;
    private String thesisTitle;

    /**
     * Khởi tạo đối tượng khóa luận tốt nghiệp.
     *
     * @param student sinh viên thực hiện
     * @param supervisor người hướng dẫn (Teacher hoặc Advisor)
     * @param thesisTitle tên khóa luận
     */
    public KLTN(T student, V supervisor, String thesisTitle) {
        this.student = student;
        this.supervisor = supervisor;
        this.thesisTitle = thesisTitle;
    }

    public String getThesisTitle() {
        return thesisTitle;
    }

    public T getStudent() {
        return student;
    }

    public V getSupervisor() {
        return supervisor;
    }

    @Override
    public int compareTo(KLTN<T, V> other) {
        return this.thesisTitle.compareToIgnoreCase(other.thesisTitle);
    }

    @Override
    public String toString() {
        return String.format("KLTN[Title: %s, %s, Supervisor: %s]",
                thesisTitle, student.toString(), supervisor.toString());
    }
}
