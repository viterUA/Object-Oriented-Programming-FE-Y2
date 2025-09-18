package finalexam.companyapp2024;


/*public class AddDepartmentGUI extends JFrame implements ActionListener {

    private final Insets topInsets = new Insets(30, 10, 0, 10);

    private final ArrayList<Department> allDepartments;

    private ArrayList<Employee> allEmployees;

    private JTextField nameField;

    public AddDepartmentGUI(ArrayList<Department> allDepartments) {

        super("Add Department Details");

        this.allDepartments = allDepartments;

        JPanel addDepartmentDetailPanel = new JPanel();
        addDepartmentDetailPanel.setLayout(new BoxLayout(addDepartmentDetailPanel, BoxLayout.Y_AXIS));
        addDepartmentDetailPanel.add(addDepartmentNamePanel());
        addDepartmentDetailPanel.add(Box.createVerticalStrut(30));
        addDepartmentDetailPanel.add(addDepartmentButtonPanel());
        addDepartmentDetailPanel.add(Box.createVerticalStrut(20));

        add(addDepartmentDetailPanel);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(600, 200);
        setLocation(300, 300);
        setVisible(true);
    }

    private JPanel addDepartmentNamePanel() {

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());

        int gridy = 0;


        JLabel nameLabel = new JLabel("Department Name");
        addComponent(panel, nameLabel, 0, gridy, 1, 1, topInsets,
                GridBagConstraints.LINE_START, GridBagConstraints.NONE);

        nameField = new JTextField(25);
        addComponent(panel, nameField, 1, gridy++, 2, 1, topInsets,
                GridBagConstraints.LINE_START, GridBagConstraints.NONE);

        return panel;
    }


    private JPanel addDepartmentButtonPanel() {

        JPanel addDepartmentButtonPanel = new JPanel();

        JButton addDepartmentButton = new JButton("Add Department");

        addDepartmentButtonPanel.add(addDepartmentButton);

        addDepartmentButton.addActionListener(this);

        return addDepartmentButtonPanel;
    }


    private void addComponent(Container container, Component component,
                              int gridx, int gridy, int gridwidth, int gridheight, Insets insets,
                              int anchor, int fill) {

        GridBagConstraints gbc = new GridBagConstraints(gridx, gridy,
                gridwidth, gridheight, 0.0, 0.0, anchor, fill, insets, 0, 0);

        container.add(component, gbc);
    }


    public void actionPerformed(ActionEvent e) {

        if (e.getActionCommand().equals("Add Department")) {

            String nameEntered = nameField.getText();

            //you must supply the rest of the code for this if section

        }
    }
}*/



