package modelLayer;

import java.sql.Date;
import modelLayer.Breeding;

public class Breeding {
	private int breedingId;
    private int cowId;
    private int mateId;
    private Date breedingDate;
    private Date expectedDueDate;
    private Date actualBirthDate;
    private int offspringCount;

    public Breeding(int breedingId, int cowId, int mateId, Date breedingDate, Date expectedDueDate, Date actualBirthDate, int offspringCount) {
        this.breedingId = breedingId;
        this.cowId = cowId;
        this.mateId = mateId;
        this.breedingDate = breedingDate;
        this.expectedDueDate = expectedDueDate;
        this.actualBirthDate = actualBirthDate;
        this.offspringCount = offspringCount;
    }

    public int getBreedingId() { return breedingId; }
    public void setBreedingId(int breedingId) { this.breedingId = breedingId; }

    public int getCowId() { return cowId; }
    public void setCowId(int cowId) { this.cowId = cowId; }

    public int getMateId() { return mateId; }
    public void setMateId(int mateId) { this.mateId = mateId; }

    public Date getBreedingDate() { return breedingDate; }
    public void setBreedingDate(Date breedingDate) { this.breedingDate = breedingDate; }

    public Date getExpectedDueDate() { return expectedDueDate; }
    public void setExpectedDueDate(Date expectedDueDate) { this.expectedDueDate = expectedDueDate; }

    public Date getActualBirthDate() { return actualBirthDate; }
    public void setActualBirthDate(Date actualBirthDate) { this.actualBirthDate = actualBirthDate; }

    public int getOffspringCount() { return offspringCount; }
    public void setOffspringCount(int offspringCount) { this.offspringCount = offspringCount; }

}
