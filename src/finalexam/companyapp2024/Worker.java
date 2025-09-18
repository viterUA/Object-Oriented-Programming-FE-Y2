package finalexam.companyapp2024;

import java.util.GregorianCalendar;

public class Worker extends Employee {
    private String role;

    public Worker(String name, String address, String eircode, GregorianCalendar startEmploymentDate, String role) {
        super(name, address, eircode, startEmploymentDate);
        setRole(role);
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String getPosition() {
        return "worker";
    }

    public String toString() {
        return super.toString() + "\nRole: " + getRole();
    }
}
