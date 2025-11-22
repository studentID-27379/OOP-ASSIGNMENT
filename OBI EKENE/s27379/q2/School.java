package s27379.q2;

public class School extends Entity {
    private String schoolName;
    private String address;
    private String phoneNumber;
    private String email;

    public School(int id, String createdDate, String updatedDate,
                  String schoolName, String address, String phoneNumber, String email)
            throws SchoolDataException {
        super(id, createdDate, updatedDate);

        if (schoolName == null || schoolName.trim().isEmpty())
            throw new SchoolDataException("School name required");
        if (address == null || address.trim().isEmpty())
            throw new SchoolDataException("Address required");
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}"))
            throw new SchoolDataException("Phone must be 10 digits");
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$"))
            throw new SchoolDataException("Invalid email");

        this.schoolName = schoolName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    // Getters & Setters
    public String getSchoolName() { return schoolName; }
    public void setSchoolName(String schoolName) throws SchoolDataException {
        if (schoolName == null || schoolName.trim().isEmpty()) throw new SchoolDataException("School name required");
        this.schoolName = schoolName;
    }

    public String getAddress() { return address; }
    public void setAddress(String address) throws SchoolDataException {
        if (address == null || address.trim().isEmpty()) throw new SchoolDataException("Address required");
        this.address = address;
    }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) throws SchoolDataException {
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) throw new SchoolDataException("Phone must be 10 digits");
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) throws SchoolDataException {
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) throw new SchoolDataException("Invalid email");
        this.email = email;
    }
}
