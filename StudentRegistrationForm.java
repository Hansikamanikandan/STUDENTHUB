import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;
import java.util.List;

public class StudentRegistrationForm extends JFrame {
    // Change these settings to match your MySQL installation.
    private static final String URL = "jdbc:mysql://localhost:3306/college";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    private final JTextField rollNoField = new JTextField(18);
    private final JTextField nameField = new JTextField(18);
    private final JTextField emailField = new JTextField(18);
    private final JTextArea addressArea = new JTextArea(3, 18);
    private final JComboBox<String> departmentBox =
            new JComboBox<>(new String[]{"Computer Science", "Information Technology",
                    "Electronics", "Electrical", "Mechanical", "Civil"});
    private final JList<String> skillList =
            new JList<>(new String[]{"Java", "C", "C++", "Web Development", "Database", "Networking"});
    private final JRadioButton maleButton = new JRadioButton("Male");
    private final JRadioButton femaleButton = new JRadioButton("Female");
    private final JRadioButton otherButton = new JRadioButton("Other");

    private final Color navy = new Color(25, 35, 65);
    private final Color violet = new Color(111, 76, 190);
    private final Color pale = new Color(242, 240, 250);

    public StudentRegistrationForm() {
        setTitle("Student Registration Portal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 720);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBorder(new EmptyBorder(22, 28, 22, 28));
        main.setBackground(pale);

        JLabel heading = new JLabel("STUDENT REGISTRATION", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 25));
        heading.setForeground(navy);
        JLabel subtitle = new JLabel("Enter student details and save them to the database",
                SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 100, 120));

        JPanel header = new JPanel(new GridLayout(2, 1, 4, 4));
        header.setOpaque(false);
        header.add(heading);
        header.add(subtitle);
        main.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 215, 235)),
                new EmptyBorder(20, 22, 20, 22)));

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        genderGroup.add(otherButton);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        genderPanel.setOpaque(false);
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);
        genderPanel.add(otherButton);

        skillList.setVisibleRowCount(3);
        skillList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        skillList.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane skillScroll = new JScrollPane(skillList);
        skillScroll.setPreferredSize(new Dimension(240, 75));

        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        addressArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane addressScroll = new JScrollPane(addressArea);

        int row = 0;
        addFormRow(form, row++, "Roll Number", rollNoField);
        addFormRow(form, row++, "Student Name", nameField);
        addFormRow(form, row++, "Email Address", emailField);
        addFormRow(form, row++, "Gender", genderPanel);
        addFormRow(form, row++, "Department", departmentBox);
        addFormRow(form, row++, "Skills (select multiple)", skillScroll);
        addFormRow(form, row, "Address", addressScroll);

        main.add(form, BorderLayout.CENTER);

        JButton insertButton = createButton("INSERT", new Color(38, 150, 105));
        JButton selectButton = createButton("SELECT ALL", violet);
        JButton clearButton = createButton("CLEAR", new Color(220, 100, 90));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 5));
        buttons.setOpaque(false);
        buttons.add(insertButton);
        buttons.add(selectButton);
        buttons.add(clearButton);
        main.add(buttons, BorderLayout.SOUTH);

        insertButton.addActionListener(e -> insertStudent());
        selectButton.addActionListener(e -> selectAllStudents());
        clearButton.addActionListener(e -> clearForm());

        setContentPane(main);
    }

    private void addFormRow(JPanel panel, int row, String label, Component component) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        fieldLabel.setForeground(navy);
        panel.add(fieldLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        if (component instanceof JTextArea) {
            gbc.fill = GridBagConstraints.BOTH;
        }
        panel.add(component, gbc);

        if (component instanceof JTextField || component instanceof JComboBox) {
            component.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            component.setPreferredSize(new Dimension(240, 32));
        }
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(11, 25, 11, 25));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private String selectedGender() {
        if (maleButton.isSelected()) return "Male";
        if (femaleButton.isSelected()) return "Female";
        if (otherButton.isSelected()) return "Other";
        return "";
    }

    private boolean validateForm() {
        if (rollNoField.getText().trim().isEmpty()
                || nameField.getText().trim().isEmpty()
                || emailField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter Roll Number, Student Name, and Email Address.",
                    "Missing Details", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (selectedGender().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a gender.",
                    "Missing Details", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void insertStudent() {
        if (!validateForm()) return;

        String sql = "INSERT INTO students "
                + "(roll_no, student_name, email, gender, department, skills, address) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        String skills = String.join(", ", skillList.getSelectedValuesList());

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, rollNoField.getText().trim());
            statement.setString(2, nameField.getText().trim());
            statement.setString(3, emailField.getText().trim());
            statement.setString(4, selectedGender());
            statement.setString(5, (String) departmentBox.getSelectedItem());
            statement.setString(6, skills);
            statement.setString(7, addressArea.getText().trim());

            statement.executeUpdate();
            JOptionPane.showMessageDialog(this, "Student registered successfully!",
                    "Insert Successful", JOptionPane.INFORMATION_MESSAGE);

        } catch (SQLIntegrityConstraintViolationException ex) {
            JOptionPane.showMessageDialog(this,
                    "That Roll Number already exists. Enter a different Roll Number.",
                    "Duplicate Roll Number", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            showDatabaseError(ex);
        }
    }

    // Retrieves every student record and displays them in a JTable.
    private void selectAllStudents() {
        String sql = "SELECT * FROM students ORDER BY roll_no";

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            ResultSetMetaData metadata = result.getMetaData();
            int columnCount = metadata.getColumnCount();
            String[] columnNames = new String[columnCount];

            for (int i = 1; i <= columnCount; i++) {
                columnNames[i - 1] = metadata.getColumnLabel(i);
            }

            DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            int count = 0;
            while (result.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = result.getObject(i);
                }
                model.addRow(row);
                count++;
            }

            if (count == 0) {
                JOptionPane.showMessageDialog(this, "No student records are available.",
                        "Student Records", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            JTable table = new JTable(model);
            table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            table.setRowHeight(26);
            table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
            table.getTableHeader().setBackground(navy);
            table.getTableHeader().setForeground(Color.WHITE);
            table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setPreferredSize(new Dimension(850, 350));

            JOptionPane.showMessageDialog(this, scrollPane,
                    "All Student Records (" + count + ")",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (SQLException ex) {
            showDatabaseError(ex);
        }
    }

    private void clearForm() {
        rollNoField.setText("");
        nameField.setText("");
        emailField.setText("");
        addressArea.setText("");
        skillList.clearSelection();
        departmentBox.setSelectedIndex(0);
        maleButton.setSelected(false);
        femaleButton.setSelected(false);
        otherButton.setSelected(false);
        rollNoField.requestFocus();
    }

    private void showDatabaseError(SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Database operation failed.\n" + ex.getMessage()
                        + "\n\nCheck that MySQL is running, the database/table exist, "
                        + "and the URL, username, password, and JDBC driver are correct.",
                "Database Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Use the default Swing look and feel if the system theme is unavailable.
            }
            new StudentRegistrationForm().setVisible(true);
        });
    }
}
