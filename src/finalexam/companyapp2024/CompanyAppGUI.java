package finalexam.companyapp2024;


/*public class CompanyAppGUI extends JFrame implements ActionListener, WindowListener {

    private JMenu departmentMenu;

    private ArrayList<Department> allDepartments = new ArrayList<>();

    private final ArrayList<Employee> allEmployees = new ArrayList<>();

    public CompanyAppGUI() {

        super("Company System");

        Container pane = getContentPane();
        pane.setBackground(new Color(200, 210, 220));

        createDepartmentMenu();

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);
        menuBar.add(departmentMenu);

        addWindowListener(this);

        setSize(400, 400);
        setLocation(200, 200);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setVisible(true);

    }

    public static void main(String[] args) {
        new CompanyAppGUI();
    }

    private void createDepartmentMenu() {

        departmentMenu = new JMenu("Department");

        String[] itemNames = {"Add", "Update", "Remove", "View"};

        for (String itemName : itemNames) {
            JMenuItem item = new JMenuItem(itemName);
            item.addActionListener(this);

            departmentMenu.add(item);
        }
    }


    public void actionPerformed(ActionEvent e) {

        if (e.getActionCommand().equals("Add"))
            addDepartmentGUI();
        else if (e.getActionCommand().equals("Update"))
            JOptionPane.showMessageDialog(null, "Updating department - not implemented yet",
                    "Updating Department", JOptionPane.INFORMATION_MESSAGE);
        else if (e.getActionCommand().equals("Remove"))
            JOptionPane.showMessageDialog(null, "Removing department - not implemented yet",
                    "Removing Department", JOptionPane.INFORMATION_MESSAGE);
        else if (e.getActionCommand().equals("View")) {
            viewDepartments();
        }
    }

    public void addDepartmentGUI() {

        new AddDepartmentGUI(allDepartments);
    }

    public void viewDepartments() {

        int i = 1;

        if (allDepartments.size() > 0)
            for (Department department : allDepartments) {
                JOptionPane.showMessageDialog(null, "Department " + i + "\n\n" + department + "\n\n",
                        "Department Details", JOptionPane.INFORMATION_MESSAGE);
                i++;
            }
        else
            JOptionPane.showMessageDialog(null, "No departments added yet!",
                    "Department Details", JOptionPane.INFORMATION_MESSAGE);

    }

    @Override
    public void windowOpened(WindowEvent e) {

    }

    @Override
    public void windowClosing(WindowEvent e) {

        //you must add the code for this method

    }

    @Override
    public void windowClosed(WindowEvent e) {

    }

    @Override
    public void windowIconified(WindowEvent e) {

    }

    @Override
    public void windowDeiconified(WindowEvent e) {

    }

    @Override
    public void windowActivated(WindowEvent e) {

    }

    @Override
    public void windowDeactivated(WindowEvent e) {

    }

    //you need to add a method for reading the array-list of Department from a file

    //you also need to add a method for writing the array-list of Department to a file

}
*/
