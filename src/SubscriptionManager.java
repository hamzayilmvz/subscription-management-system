import java.util.HashMap;
import java.util.Map;

public class SubscriptionManager {

    private Map<Integer, Subscription> subscriptions = new HashMap<>();

    public boolean addSubscription(Subscription subscription) {
        if (subscriptions.containsKey(subscription.getId())) {
            return false;
        }
        subscriptions.put(subscription.getId(), subscription);
        return true;
    }

    public boolean pauseSubscription(int id) {
        Subscription s = subscriptions.get(id);
        if (s == null) {
            return false;
        }
        return s.pause();
    }

    public boolean resumeSubscription(int id) {
        Subscription s = subscriptions.get(id);
        if (s == null) {
            return false;
        }
        return s.resume();
    }

    public boolean cancelSubscription(int id) {
        Subscription s = subscriptions.get(id);
        if (s == null) {
            return false;
        }
        return s.cancel();
    }

    public void listSubscriptions() {
        if (subscriptions.isEmpty()) {
            System.out.println("No subscriptions");
            return;
        }

        for (Subscription s : subscriptions.values()) {
            System.out.println(s);
        }
    }
}
