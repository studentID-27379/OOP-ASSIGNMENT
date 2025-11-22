package s27379.q2;

public class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws SchoolDataException {
        if (id <= 0) throw new SchoolDataException("ID must be > 0");
        if (createdDate == null || createdDate.trim().isEmpty()) throw new SchoolDataException("Created date required");
        if (updatedDate == null || updatedDate.trim().isEmpty()) throw new SchoolDataException("Updated date required");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) throws SchoolDataException {
        if (id <= 0) throw new SchoolDataException("ID must be > 0");
        this.id = id;
    }

    public String getCreatedDate() { return createdDate; }
    public void setCreatedDate(String createdDate) throws SchoolDataException {
        if (createdDate == null || createdDate.trim().isEmpty()) throw new SchoolDataException("Created date required");
        this.createdDate = createdDate;
    }

    public String getUpdatedDate() { return updatedDate; }
    public void setUpdatedDate(String updatedDate) throws SchoolDataException {
        if (updatedDate == null || updatedDate.trim().isEmpty()) throw new SchoolDataException("Updated date required");
        this.updatedDate = updatedDate;
    }
}

