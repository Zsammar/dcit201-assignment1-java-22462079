// Full Name: Ahmed Sama || Student ID: 22462079 || QUESTION 3


public class PayrollTest {
  public static void main(String[] args) {
    Employee[] staff = {
      new Employee("Akua Mensah", "E001", 4000),
      new HourlyEmployee("Yaw Asante", "E002", 20, 170),
      new CommissionEmployee("Efua Darko", "E003", 1500, 20000, 0.05),
      new Intern("Yaa Adom", "E004")
    };

    for (Employee e : staff) {
      System.out.println(e);
    }

    System.out.printf("\nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
    System.out.printf("Default bonus for %s: GHS %.2f%n",
              staff[0].getName(), Payroll.calculateBonus(staff[0]));

    System.out.printf("15%% bonus %s: GHS %.2f%n",
              staff[0].getName(), Payroll.calculateBonus(staff[0], 15));

    for (Employee e : staff) {
      System.out.println(Payroll.describe(e));
    }

    System.out.println("\n====== OVERTIME CHECK ======");
    // exactly 160 hours earns no overtime
    System.out.println(new HourlyEmployee("Test Worker", "T001", 20, 160));
    System.out.println("Staff ID of first employee: " + staff[0].getStaffId());
  }
}
