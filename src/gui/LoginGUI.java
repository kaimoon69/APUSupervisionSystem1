/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.*;
import java.awt.*;
import java.util.List;

// Mock FileHandler for demonstration
class FileHandler {
public static List<User> readUsers() { return List.of(new User("s001","pass","John Doe","[j@apu.edu](mailto:j@apu.edu)","STUDENT")); }
public static List<Student> readStudents() { return List.of(new Student("s001","pass","John Doe","[j@apu.edu](mailto:j@apu.edu)","S001","Intake1","CS")); }
}

class User {
private String userId, password, name, email, role;
public User(String userId, String password, String name, String email, String role) {
this.userId=userId; this.password=password; this.name=name; this.email=email; this.role=role;
}
public String getUserId(){return userId;} public String getPassword(){return password;} public String getRole(){return role;}
}

class Student extends User {
private String studentId, intake, program;
public Student(String userId, String password, String name, String email, String studentId, String intake, String program) {
super(userId,password,name,email,"STUDENT");
this.studentId=studentId; this.intake=intake; this.program=program;
}
public String getStudentId(){return studentId;}
}

public class LoginGUI extends JFrame {
private JTextField userField;
private JPasswordField passField;
private JComboBox<String> roleBox;


public LoginGUI() {
    setTitle("APU Supervision System - Login");
    setSize(460, 320);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    initUI();
}

private void initUI() {
    JPanel root = new JPanel(new BorderLayout());
    root.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
    root.setBackground(new Color(245,247,250));

    JLabel title = new JLabel("<html><b>APU Supervision<br>Management System</b></html>", SwingConstants.CENTER);
    title.setFont(new Font("SansSerif", Font.BOLD, 18));
    root.add(title, BorderLayout.NORTH);

    JPanel form = new JPanel(new GridBagLayout());
    form.setBackground(root.getBackground());
    GridBagConstraints c = new GridBagConstraints();
    c.insets = new Insets(8,8,8,8);
    c.anchor = GridBagConstraints.WEST;

    userField = new JTextField(20);
    passField = new JPasswordField(20);
    roleBox = new JComboBox<>(new String[]{"STUDENT", "SUPERVISOR", "ADMIN"});
    JButton loginBtn = new JButton("Login");
    loginBtn.setPreferredSize(new Dimension(120,32));

    c.gridx=0;c.gridy=0;form.add(new JLabel("User ID:"),c);
    c.gridx=1;form.add(userField,c);

    c.gridx=0;c.gridy=1;form.add(new JLabel("Password:"),c);
    c.gridx=1;form.add(passField,c);

    c.gridx=0;c.gridy=2;form.add(new JLabel("Role:"),c);
    c.gridx=1;form.add(roleBox,c);

    c.gridx=0;c.gridy=3;c.gridwidth=2;c.anchor=GridBagConstraints.CENTER;
    form.add(loginBtn,c);

    root.add(form, BorderLayout.CENTER);

    JLabel footer = new JLabel("If no data files found they will be created automatically.", SwingConstants.CENTER);
    footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
    root.add(footer, BorderLayout.SOUTH);

    add(root);

    loginBtn.addActionListener(e -> doLogin());
}

private void doLogin() {
    String id = userField.getText().trim();
    String pw = new String(passField.getPassword());
    String role = (String) roleBox.getSelectedItem();

    for (User u : FileHandler.readUsers()) {
        if (u.getUserId().equals(id) && u.getPassword().equals(pw) && u.getRole().equals(role)) {
            if ("STUDENT".equals(role)) {
                for (Student s : FileHandler.readStudents()) {
                    if (s.getUserId().equals(id)) {
                        JOptionPane.showMessageDialog(this, "Student login successful: " + s.getStudentId());
                        return;
                    }
                }
                JOptionPane.showMessageDialog(this, "Student record not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(this, "Login successful!");
            return;
        }
    }
    JOptionPane.showMessageDialog(this, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
}

public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new LoginGUI().setVisible(true));
}


}

