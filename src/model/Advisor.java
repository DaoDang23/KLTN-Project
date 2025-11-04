package model;

/**
 * Không có ID riêng, chỉ có họ tên và email.
 */
public class Advisor extends Person {

    /**
     * Khởi tạo đối tượng Advisor.
     *
     * @param fullName họ tên người hướng dẫn
     * @param email email người hướng dẫn
     */
    public Advisor(String fullName, String email) {
        super(fullName, email);
    }

    @Override
    public String toString() {
        return String.format("Advisor[%s]", super.toString());
    }
}
