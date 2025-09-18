package finalexam.companyapp2024;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public abstract class Employee {
    private int employeeID;
    private String name;
    private String address;
    private String eircode;
    private GregorianCalendar startEmploymentDate;
    private int pointOnSalaryScale;
    private static int IDCounter;

    public Employee(String name, String address, String eircode, GregorianCalendar startEmploymentDate) {
        setName(name);
        setAddress(address);
        setEircode(eircode);
        setStartEmploymentDate(startEmploymentDate);
        setEmployeeID();
        setPointOnSalaryScale();
    }

    public int getEmployeeID() {
        return employeeID;
    }

    private void setEmployeeID() {
        employeeID = IDCounter++;
    }

    private void incrementID(){
        IDCounter++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEircode() {
        return eircode;
    }

    public void setEircode(String eircode) {
        this.eircode = eircode;
    }

    public GregorianCalendar getStartEmploymentDate() {
        return startEmploymentDate;
    }

    public void setStartEmploymentDate(GregorianCalendar startEmploymentDate) {
        this.startEmploymentDate = startEmploymentDate;
    }

    public int getPointOnSalaryScale() {
        return pointOnSalaryScale;
    }

    public double calculateSalary() {
        double salary = 0;
        if(getPosition().contains("manager")){
             salary = 90000*Math.pow((1+0.05), getPointOnSalaryScale() -1 );
        }
        if (getPosition().contains("worker")) {
            salary = 40000 * Math.pow((1 + 0.03), getPointOnSalaryScale() - 1);
        }
        return salary;
    }

    private void setPointOnSalaryScale() {

        GregorianCalendar today = new GregorianCalendar();
        if(today.get(Calendar.YEAR) == getStartEmploymentDate().get(Calendar.YEAR) ||
                today.get(Calendar.MONTH) > getStartEmploymentDate().get(Calendar.MONTH)) {
            pointOnSalaryScale = 1;
        }
        if(today.get(Calendar.YEAR) > getStartEmploymentDate().get(Calendar.YEAR) ||
        today.get(Calendar.MONTH) < getStartEmploymentDate().get(Calendar.MONTH)) {
            pointOnSalaryScale = today.get(Calendar.YEAR) - getStartEmploymentDate().get(Calendar.YEAR);
            if(pointOnSalaryScale > 20)
                pointOnSalaryScale=20;
            else
                pointOnSalaryScale = today.get(Calendar.YEAR) - getStartEmploymentDate().get(Calendar.YEAR);
        }

    }

    public abstract String getPosition();

    public String toString() {
        String str = "Employee ID: " + getEmployeeID() + "\nEmployee Name: " + getName() + "\nEmployee Position: " + getPosition() + "\nEmployee Address: " + getAddress() +
                "\nEmployee eircode: " + getEircode() + "\nEmployee start date of employment: ";

        Date startDate = startEmploymentDate.getTime();

        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
        if(startDate != null) {
            str += format.format(startDate);
        }else{
            str += "Unidentified";
        }

        str+= "\nEmployee Point on Salary Scale: " + getPointOnSalaryScale() +
        "\nEmployee Salary: €" + String.format("%.2f",calculateSalary());

        return str;

    }
}
