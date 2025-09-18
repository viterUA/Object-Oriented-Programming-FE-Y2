package finalexam.companyapp2024;

import java.util.Arrays;
import java.util.GregorianCalendar;

public class Manager extends Employee {
    private String[] benefits;

    public Manager(String name, String address, String eircode, GregorianCalendar startEmploymentDate, String[] benefits) {
        super(name, address, eircode, startEmploymentDate);
        setBenefits(benefits);
    }

    public String[] getBenefits() {
        return benefits;
    }

    public void setBenefits(String[] benefits) {
        this.benefits = benefits;
    }

    public String getPosition(){
        return "manager";
    }

    public String toString() {
        return super.toString() + "\nEmployee Salary: " + "\nBenefits: " + Arrays.toString(getBenefits());
    }
}
