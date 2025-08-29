package modelLayer;

import java.math.BigDecimal;
import java.sql.Date;
import modelLayer.FeedInventory;
import java.math.BigDecimal;
import java.sql.Date;


public class FeedInventory {
	private int feedId;
    private String feedType;
    private BigDecimal quantityKg;
    private Date lastUpdated;
    private String notes;

    public FeedInventory(int feedId, String feedType, BigDecimal quantityKg, Date lastUpdated, String notes) {
        this.feedId = feedId;
        this.feedType = feedType;
        this.quantityKg = quantityKg;
        this.lastUpdated = lastUpdated;
        this.notes = notes;
    }

    public int getFeedId() { return feedId; }
    public void setFeedId(int feedId) { this.feedId = feedId; }

    public String getFeedType() { return feedType; }
    public void setFeedType(String feedType) { this.feedType = feedType; }

    public BigDecimal getQuantityKg() { return quantityKg; }
    public void setQuantityKg(BigDecimal quantityKg) { this.quantityKg = quantityKg; }

    public Date getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(Date lastUpdated) { this.lastUpdated = lastUpdated; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

}
