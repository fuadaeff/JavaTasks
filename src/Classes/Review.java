package Classes;

import Interfaces.Identifiable;

import java.time.LocalDate;
import java.util.Locale;
import java.util.UUID;

public class Review implements Identifiable{
    private UUID id;
    private UUID carId;
    private String reviewerName;
    private int rating;
    private String comment;
    private LocalDate date;

    public Review(UUID carId,String reviewerName,int rating,String comment){
        this.id = UUID.randomUUID();
        this.carId = carId;
        this.reviewerName = reviewerName;
        this.rating = rating;
        this.comment = comment;
        this.date = LocalDate.now();
    }

    public UUID getId() {
        return id;
    }
    public UUID getCarId() {
        return carId;
    }
    public int getRating() {
        return  rating;
    }
    public String getReviewerName() {
        return  reviewerName;
    }
    public String getComment() {
        return comment;
    }

    public String toString() {
        return reviewerName + " " + rating + " - " + comment;
    }
}
