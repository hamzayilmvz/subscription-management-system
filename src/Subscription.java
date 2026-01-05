import java.time.LocalDate;

public class Subscription {

    private int id;
    private String userEmail;
    private SubscriptionStatus status;
    private LocalDate startDate;
    private LocalDate endDate;

    public Subscription(int id, String userEmail) {
        this.id = id;
        this.userEmail = userEmail;
        this.status = SubscriptionStatus.ACTIVE;
        this.startDate = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public SubscriptionStatus getStatus() {
        return status;
    }

    public boolean pause() {
        if (status != SubscriptionStatus.ACTIVE) {
            return false;
        }
        status = SubscriptionStatus.PAUSED;
        return true;
    }

    // PAUSED → ACTIVE
    public boolean resume() {
        if (status != SubscriptionStatus.PAUSED) {
            return false;
        }
        status = SubscriptionStatus.ACTIVE;
        return true;
    }

    public boolean cancel() {
        if (status == SubscriptionStatus.CANCELLED || status == SubscriptionStatus.EXPIRED) {
            return false;
        }
        status = SubscriptionStatus.CANCELLED;
        return true;
    }
    public boolean expire() {
        if (status == SubscriptionStatus.CANCELLED || status == SubscriptionStatus.EXPIRED) {
            return false;
        }
        status = SubscriptionStatus.EXPIRED;
        return true;
    }

    @Override
    public String toString() {
        return "Subscription{" +
                "id=" + id +
                ", userEmail='" + userEmail + '\'' +
                ", status=" + status +
                ", startDate=" + startDate +
                '}';
    }
}