// Full Name: Ahmed Sama || Student ID: 22462079 || QUESTION 2

public class Taxi extends Vehicle {
  private boolean airConditioned;

  public Taxi(String reg, double baseFare, boolean airConditioned) {
    super(reg, 4, baseFare);  //taxi has a capacity of 4 passengers
    this.airConditioned = airConditioned;
}

@Override
public double calculateFare(double km) {
  double fare = super.calculateFare(km);

  if (airConditioned) {
    fare = fare * 1.20; // fare increases by 20% if air-conditioned
  }
  return fare;
}

@Override
public String getDetails() {
  return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");

  }

  @Override
  public String getRegistrationNumber() {
    return "X";
  }
}
