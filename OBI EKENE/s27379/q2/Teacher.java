package s27379.q2;

public class Teacher extends Department {
    private String teacherName;
    private String subject;
    private String teacherEmail;
    private String phone;

    public Teacher(int id, String createdDate, String updatedDate,
                   String schoolName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String teacherName, String subject, String teacherEmail, String phone)
            throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode);

        if (teacherName == null || teacherName.trim().isEmpty()) throw new SchoolDataException("Teacher name required");
        if (subject == null || subject.trim().isEmpty()) throw new SchoolDataException("Subject required");
        if (teacherEmail == null || !teacherEmail.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) throw new SchoolDataException("Invalid teacher email");
        if (phone == null || !phone.matches("\\d{10}")) throw new SchoolDataException("Teacher phone must be 10 digits");

        this.teacherName = teacherName;
        this.subject = subject;
        this.teacherEmail = teacherEmail;
        this.phone = phone;
    }

    // Getters & Setters
    public String getTeacherName() { return teacherName; }
    public void setTeacherName(String teacherName) throws SchoolDataException {
        if (teacherName == null || teacherName.trim().isEmpty()) throw new SchoolDataException("Teacher name required");
        this.teacherName = teacherName;
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) throws SchoolDataException {
        if (subject == null || subject.trim().isEmpty()) throw new SchoolDataException("Subject required");
        this.subject = subject;
    }

    public String getTeacherEmail() { return teacherEmail; }
    public void setTeacherEmail(String teacherEmail) throws SchoolDataException {
        if (teacherEmail == null || !teacherEmail.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) throw new SchoolDataException("Invalid teacher email");
        this.teacherEmail = teacherEmail;
    }

    public String getPhone() { return phone; }
    public void setPhone(String phone) throws SchoolDataException {
        if (phone == null || !phone.matches("\\d{10}")) throw new SchoolDataException("Teacher phone must be 10 digits");
        this.phone = phone;
    }
}
