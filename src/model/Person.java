package model;

/**
 * Bao gồm họ tên và email.
 */
public abstract class Person {
    protected String fullName;
    protected String email;

    /**
     * Khởi tạo đối tượng Person.
     *
     * @param fullName họ và tên đầy đủ
     * @param email địa chỉ email
     */
    public Person(String fullName, String email) {
        this.fullName = fullName;
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return String.format("Name: %s, Email: %s", fullName, email);
    }
}
