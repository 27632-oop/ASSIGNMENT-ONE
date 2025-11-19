package q1;

import java.util.Date;

public class Entity {
    private int id;
    private Date createdDate;
    private Date updatedDate;
    
    public Entity(int id, Date createdDate, Date updatedDate) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be greater than 0");
        }
        if (createdDate == null) {
            throw new IllegalArgumentException("Created date cannot be null");
        }
        if (updatedDate == null) {
            throw new IllegalArgumentException("Updated date cannot be null");
        }
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }
    
    public int getId() {
        return id;
    }
    
    public Date getCreatedDate() {
        return createdDate;
    }
    
    public Date getUpdatedDate() {
        return updatedDate;
    }
    
    @Override
    public String toString() {
        return "Entity{" +
                "id=" + id +
                ", createdDate=" + createdDate +
                ", updatedDate=" + updatedDate +
                '}';
    }
}

