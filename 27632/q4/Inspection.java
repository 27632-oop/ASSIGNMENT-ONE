package q4;

import java.util.Date;

public class Inspection extends Delivery {
    private String inspectorName;
    private String status;
    private String remarks;
    
    public Inspection(int id, Date createdDate, Date updatedDate, String orgName, String address, String contactEmail,
                      String deptName, String deptCode,
                      String supplierName, String supplierTIN, String contact,
                      String productName, double unitPrice, int quantity,
                      String poNumber, Date orderDate, double totalAmount,
                      Date deliveryDate, String deliveredBy,
                      String inspectorName, String status, String remarks) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
              supplierName, supplierTIN, contact, productName, unitPrice, quantity,
              poNumber, orderDate, totalAmount, deliveryDate, deliveredBy);
        if (status == null || (!status.equals("Passed") && !status.equals("Failed"))) {
            throw new IllegalArgumentException("Status must be 'Passed' or 'Failed'");
        }
        this.inspectorName = inspectorName;
        this.status = status;
        this.remarks = remarks;
    }
    
    public String getInspectorName() {
        return inspectorName;
    }
    
    public String getStatus() {
        return status;
    }
    
    public String getRemarks() {
        return remarks;
    }
    
    @Override
    public String toString() {
        return "Inspection{" +
                super.toString() +
                ", inspectorName='" + inspectorName + '\'' +
                ", status='" + status + '\'' +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}

