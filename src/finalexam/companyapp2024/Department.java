package finalexam.companyapp2024;

import java.util.ArrayList;

public class Department{
    private String name;
    private Manager manager;
    private ArrayList<Worker> workers;

    public Department(String name, Manager manager) {
        setName(name);
        setManager(manager);
        ArrayList<Worker> workers = new ArrayList<>();
        setWorkers(workers);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    public ArrayList<Worker> getWorkers() {
        return workers;
    }

    public void setWorkers(ArrayList<Worker> workers) {
        this.workers = workers;
    }

    public void addWorker(Worker w) {
        workers.add(w);
    }

    public String toString() {
        return "Department Name: " + getName() + "\n\n" +
                "Department Manager details: \n\n" + getManager() + "\n\n"+
                "Department worker Details: \n\n";

    }
}
