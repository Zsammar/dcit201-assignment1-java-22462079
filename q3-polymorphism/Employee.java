// Full Name: Ahmed Sama || Student ID: 22462079 || QUESTION 3


public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
      this.name = name;
      this.staffId = staffId;
      this.monthlySalary = monthlySalary;
    }
  
    public String getName() {
      return name;
    }

    public String getStaffId() {
      return staffId;
    }

    public double calculatePay() {
      return monthlySalary;
    }

    public String getRole() {
      return "Salaried";
    }

    @Override
    public String toString() { 
      // calling the methods makes each subclass show its own role and pay.
        
      return String.format("\n%s | %s | %s | GHS %.2f", staffId, name, getRole(), calculatePay());
    }
    

}
