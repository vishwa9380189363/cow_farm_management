package modelLayer;

import java.sql.Date;

public class HealthRecord {
	private int recordId;
    private int cowId;
    private Date date;
    private String type;
    private String description;
    private String veterinarian;

    public HealthRecord(int recordId, int cowId, Date date, String type, String description, String veterinarian) {
        this.recordId = recordId;
        this.cowId = cowId;
        this.date = date;
        this.type = type;
        this.description = description;
        this.veterinarian = veterinarian;
    }
    
    public int getRecordId() { return recordId; }
    public void setRecordId(int recordId) { this.recordId = recordId; }

    public int getCowId() { return cowId; }
    public void setCowId(int cowId) { this.cowId = cowId; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getVeterinarian() { return veterinarian; }
    public void setVeterinarian(String veterinarian) { this.veterinarian = veterinarian; }

}
