// Full Name: Ahmed Sama || Student ID: 22462079 || QUESTION 2

public class VipBus extends IntercityBus {
  private boolean hasWifi;

  public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
    super(registrationNumber, capacity, baseFare, company);
    this.hasWifi = hasWifi;
  }

  @Override
  public double calculateFare(double km) {
    return 1.5 * super.calculateFare(km); // VIP bus fare is 1.5 times the base fare
  }

  @Override
  public String getDetails() {
    return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
  }

  
}
