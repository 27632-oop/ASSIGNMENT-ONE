package q1;

import java.util.Date;

public class Category extends Warehouse {
    private String categoryName;
    private String categoryCode;
    
    public Category(int id, Date createdDate, Date updatedDate, String warehouseName,
                    String location, String contactNumber, String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
        if (categoryCode == null || categoryCode.length() < 3) {
            throw new IllegalArgumentException("Category code must be at least 3 characters");
        }
        if (!categoryCode.matches("^[a-zA-Z0-9]+$")) {
            throw new IllegalArgumentException("Category code must be alphanumeric");
        }
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }
    
    public String getCategoryName() {
        return categoryName;
    }
    
    public String getCategoryCode() {
        return categoryCode;
    }
    
    @Override
    public String toString() {
        return "Category{" +
                super.toString() +
                ", categoryName='" + categoryName + '\'' +
                ", categoryCode='" + categoryCode + '\'' +
                '}';
    }
}

