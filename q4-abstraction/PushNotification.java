// Full Name: Ahmed Sama || Student ID: 22462079 || QUESTION 4


public class PushNotification extends Notification {
  public PushNotification(String recipient, String message) {
    super(recipient, message);
  }

  @Override
  public String getChannel() {
    return "Push";
  }

  @Override
  public boolean isValidRecipient() {
    return getRecipient() != null && getRecipient().startsWith("tok_") && getRecipient().length() >= 12;
  }

  @Override
  public double getCost() {
    return 0;
  }
}
