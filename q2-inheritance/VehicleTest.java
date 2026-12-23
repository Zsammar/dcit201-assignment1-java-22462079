// Full Name: Ahmed Sama || Student ID: 22462079 || QUESTION 2

public class VehicleTest {
  
  public static void main(String[] args) {
    Vehicle[] vehicles = {
      new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
      new Taxi("GT-5678-23", 10.00, true),
      new IntercityBus("AS-2468-22", 45, 50.00, "STC"),
      new VipBus("GW-1357-25", 30, 50.00, "VIP Jeoun", true)
    };

    for (Vehicle v : vehicles) {
      System.out.println(v.getDetails());
      System.out.printf("Fare for 20km: GHS %.2f%n", v.calculateFare(20));
   }

   System.out.println("\n====== OTHER CHECKS ======");
   Taxi noAc = new Taxi("GE-1111-21", 10.00, false);
   System.out.println(noAc.getDetails());
   System.out.printf("Fare for 20 km without A/C: GHS %.2f%n", noAc.calculateFare(20));
   System.out.println("getRegistrationNumber(): " + noAc.getRegistrationNumber());
   System.out.println("getCapacity(): " + noAc.getCapacity());
   System.out.println("getCompany(): " + ((IntercityBus) vehicles[3]).getCompany());

    }
  }

