package finalexam.companyapp2024;

import javax.print.attribute.standard.MediaSize;
import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class TestSystem {
    public static void main(String[] args) {

        Manager m1 = new Manager("Jack O' Looney", "Spa Street, Killarney, Co. Kerry",
                "V76HY23", new GregorianCalendar(2016, Calendar.OCTOBER, 23),
                new String[]{"VHI", "Car Allowance", "Dental Care"});

        Manager m2 = new Manager("Mary Casey", "Strand Rd, Douglas, Co. Cork",
                "N78BQ4Z", new GregorianCalendar(2009, Calendar.JULY, 16),
                new String[]{"Dental Care", "Free Creche"});



        //System.out.println(m1 + "\n\n" + m2 + "\n\n");

        Worker w1 = new Worker("Jack O'Roarke", "18 Rockstreet, Cashel, Co. Tipperary", "E34V128", new GregorianCalendar(2013, Calendar.JANUARY, 18), "Fitter");
        Worker w2 = new Worker("Robert Robinson", "56 Lakeview, Moate, Co. Meath", "T29E162", new GregorianCalendar(2019, Calendar.AUGUST, 9), "Electrician");
        Worker w3 = new Worker("James King", "25 Wellsroad, Tuam, Co. Galway", "Z78F322", new GregorianCalendar(2018, Calendar.OCTOBER, 13), "Maintenance");
        Worker w4 = new Worker("Shiela Courtney", "12 Springfield Rd, New Ross, Co. Wexford", "W56Y343", new GregorianCalendar(2002, Calendar.FEBRUARY, 2), "Accountant");
        Worker w5 = new Worker("Sally O Brien", "122 Rockpark Avenue, Finglas, Co. Dublin", "T78H7R4", new GregorianCalendar(2009, Calendar.JUNE, 19), "Procurement");

        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(m1);
        employees.add(m2);
        employees.add(w1);
        employees.add(w2);
        employees.add(w3);
        employees.add(w4);
        employees.add(w5);

        ArrayList<Manager> allManagers = new ArrayList<>();
        allManagers.add(m1);
        allManagers.add(m2);

        ArrayList<Worker> allWorkers = new ArrayList<>();
        allWorkers.add(w1);
        allWorkers.add(w2);
        allWorkers.add(w3);
        allWorkers.add(w4);
        allWorkers.add(w5);

        Department d1 = new Department("Engineering", m1);
        Department d2 = new Department("Finance", m2);

        ArrayList<Department> allDepartments = new ArrayList<>();
        allDepartments.add(d1);
        allDepartments.add(d2);

        for(Department d: allDepartments) {
            String listWorkers ="";

            if(d.getName().contains("Engineering")) {
                listWorkers += w1.toString() + "\n\n" + w2.toString() + "\n\n" +w3.toString();
            }
            else if(d.getName().contains("Finance")) {
                listWorkers += w4.toString() + "\n\n" + w5.toString();
            }


            System.out.println("\n\nDepartment details are as follows: \n\n" + d + listWorkers);
        }

        }

    }

