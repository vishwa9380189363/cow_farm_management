package modelLayer;

import java.sql.Date;

public class Cow {
	private int cowId;
    private String name;
    private String breed;
    private Date birthDate;
    private String gender;
    private String status;

    public Cow(int cowId, String name, String breed, Date birthDate, String gender, String status) {
        this.cowId = cowId;
        this.name = name;
        this.breed = breed;
        this.birthDate = birthDate;
        this.gender = gender;
        this.status = status;
    }

    // Getters and Setters
    public int getCowId() { return cowId; }
    public void setCowId(int cowId) { this.cowId = cowId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

}
