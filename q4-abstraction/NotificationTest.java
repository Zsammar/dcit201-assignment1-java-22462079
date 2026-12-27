// Full Name: Ahmed Sama || Student ID: 22462079 || QUESTION 4


public class NotificationTest {
  public static void main(String[] args) {
    NotificationService service = new NotificationService();

    // "A" repeated 200 times makes an SMS that is charged as 2 parts.
    String longMessage = "A".repeat(200);

    service.add(new SmsNotification("0241234567", "Lectures start on Monday"));
    service.add(new SmsNotification("0551234567", longMessage));
    service.add(new EmailNotification("student@st.ug.edu.gh", "Your registration for teh semester has been confirmed."));
    service.add(new PushNotification("tok_abc12345", "New grades available."));
    service.add(new SmsNotification("12345", "This one is a bad number."));
    service.add(new EmailNotification("student.ug@edu", "No dot after @ sign."));
    service.add(new PushNotification("tok_1", "This token is too short."));

    System.out.println("\n===== SENDING =====");
    double total = service.sendAll();
    System.out.printf("Total cost: GHS %.2f%n", total);

    System.out.println("\n===== SCHEDULING =====");
    service.scheduleAll("2027-03-15 08:00");
  
  }
}
