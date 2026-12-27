// Full Name: Ahmed Sama || Student ID: 22462079 || QUESTION 4


import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications = new ArrayList<>();
    
    public void add(Notification notification) {
      notifications.add(notification);
    }

    public double sendAll() {
      double total = 0;
      for (Notification n : notifications) {
        System.out.println(n.send());
        if (n.isValidRecipient()) {
          total += n.getCost();
        }
      }
      return total;
    }

    public void scheduleAll(String dateTime) {
      for (Notification n : notifications) {
        if (n instanceof Schedulable s && n.isValidRecipient()) {
          System.out.println(s.schedule(dateTime));
        }
      }
    }
}
