// Full Name: Ahmed Sama || Student ID: 22462079 || QUESTION 3


public class Intern extends Employee {
    public Intern(String name, String staffId) {
      super(name, staffId, 1200.0); //a fixed stipend of GHS1,200
    }

    @Override
    public String getRole() {
      return "Intern";
    }
}
