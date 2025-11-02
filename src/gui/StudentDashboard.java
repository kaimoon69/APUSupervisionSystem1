/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package gui;

import models.Student;
import models.appointment;
import models.User;
import utils.FileHandler;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class StudentDashboard extends JFrame {
private Student currentStudent;
private JPanel left;
private final JTextArea textArea;

public StudentDashboard(Student student) {
    this.currentStudent = student;
    setTitle("Student Dashboard - " + student.getName());
    setSize(900, 520);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    left = new JPanel();
    left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
    left.setPreferredSize(new Dimension(220, 0));
    left.setBackground(new Color(250, 250, 252));
    left.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

    JButton btnViewSup = new JButton("View Supervisor");
    JButton btnMake = new JButton("Make Appointment");
    JButton btnManage = new JButton("Manage Appointments");
    JButton btnFeedback = new JButton("View Feedback");
    JButton btnSummary = new JButton("Appointment Summary");
    JButton btnChangePass = new JButton("Change Password");
    JButton btnLogout = new JButton("Logout");
    JButton rescheduleBtn = new JButton("Reschedule Appointment");
    JButton cancelBtn = new JButton("Cancel Appointment");

    Dimension d = new Dimension(196, 36);
    for (JButton b : new JButton[]{btnViewSup, btnMake, btnManage, btnFeedback, btnSummary, btnChangePass, btnLogout}) {
        b.setMaximumSize(d);
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        left.add(b);
        left.add(Box.createVerticalStrut(8));
    }
    left.add(rescheduleBtn);
    left.add(Box.createVerticalStrut(8));
    left.add(cancelBtn);

    textArea = new JTextArea();
    textArea.setEditable(false);
    textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
    JScrollPane sc = new JScrollPane(textArea);

    getContentPane().setLayout(new BorderLayout());
    add(left, BorderLayout.WEST);
    add(sc, BorderLayout.CENTER);

    btnViewSup.addActionListener(e -> showSupervisor());
    btnMake.addActionListener(e -> makeAppointment());
    btnManage.addActionListener(e -> manageAppointments());
    btnFeedback.addActionListener(e -> viewFeedback());
    btnSummary.addActionListener(e -> showSummary());
    btnChangePass.addActionListener(e -> changePassword());
    btnLogout.addActionListener(e -> { new LoginGUI().setVisible(true); dispose(); });

    rescheduleBtn.addActionListener(e -> rescheduleAppointment());
    cancelBtn.addActionListener(e -> cancelAppointment());

    showSupervisor();
}

private void rescheduleAppointment() {
    List<appointment> all = FileHandler.readappointments();
    List<appointment> myApps = all.stream()
            .filter(a -> a.getStudentId().equals(currentStudent.getUserId()))
            .collect(Collectors.toList());
    if (myApps.isEmpty()) {
        JOptionPane.showMessageDialog(this, "You have no appointments to reschedule.", "Info", JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    String[] choices = myApps.stream()
            .map(a -> a.getAppointmentId() + " | " + a.getDateTime() + " | " + a.getStatus())
            .toArray(String[]::new);
    String sel = (String) JOptionPane.showInputDialog(this, "Select appointment to reschedule:", "Reschedule",
            JOptionPane.PLAIN_MESSAGE, null, choices, choices[0]);
    if (sel == null) return;

    String chosenId = sel.split("\\|")[0].trim();
    String newDt = JOptionPane.showInputDialog(this, "Enter new date/time (YYYY-MM-DD HH:MM):");
    if (newDt == null || newDt.trim().isEmpty()) return;
    if (!newDt.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}")) {
        JOptionPane.showMessageDialog(this, "Invalid format. Use YYYY-MM-DD HH:MM", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    boolean updated = false;
    for (appointment a : all) {
        if (a.getAppointmentId().equals(chosenId) && a.getStudentId().equals(currentStudent.getUserId())) {
            a.setDateTime(newDt);
            a.setStatus("PENDING");
            updated = true;
            break;
        }
    }

    if (updated) {
        FileHandler.writeAppointments(all);
        JOptionPane.showMessageDialog(this, "Appointment rescheduled successfully.");
        showSummary();
    } else {
        JOptionPane.showMessageDialog(this, "Appointment not found.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}

private void cancelAppointment() {
    List<appointment> all = FileHandler.readappointments();
    List<appointment> myApps = all.stream()
            .filter(a -> a.getStudentId().equals(currentStudent.getUserId()))
            .collect(Collectors.toList());
    if (myApps.isEmpty()) {
        JOptionPane.showMessageDialog(this, "You have no appointments to cancel.", "Info", JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    String[] choices = myApps.stream()
            .map(a -> a.getAppointmentId() + " | " + a.getDateTime() + " | " + a.getStatus())
            .toArray(String[]::new);
    String sel = (String) JOptionPane.showInputDialog(this, "Select appointment to cancel:", "Cancel Appointment",
            JOptionPane.PLAIN_MESSAGE, null, choices, choices[0]);
    if (sel == null) return;

    String chosenId = sel.split("\\|")[0].trim();
    int conf = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel " + chosenId + "?", "Confirm", JOptionPane.YES_NO_OPTION);
    if (conf != JOptionPane.YES_OPTION) return;

    boolean removed = false;
    for (appointment a : all) {
        if (a.getAppointmentId().equals(chosenId) && a.getStudentId().equals(currentStudent.getUserId())) {
            a.setStatus("CANCELLED");
            removed = true;
            break;
        }
    }

    if (removed) {
        FileHandler.writeAppointments(all);
        JOptionPane.showMessageDialog(this, "Appointment cancelled.");
        showSummary();
    } else {
        JOptionPane.showMessageDialog(this, "Appointment not found.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}

private void showSupervisor() {
    String supId = currentStudent.getAssignedSupervisorId();
    StringBuilder sb = new StringBuilder();
    sb.append("=== Student Info ===\n")
            .append("Name: ").append(currentStudent.getName()).append("\n")
            .append("Student ID: ").append(currentStudent.getStudentId()).append("\n")
            .append("Program: ").append(currentStudent.getProgram()).append("\n")
            .append("Intake: ").append(currentStudent.getIntake()).append("\n\n")
            .append("=== Supervisor ===\n");

    if (supId == null || supId.isEmpty()) {
        sb.append("No supervisor assigned.\n");
    } else {
        List<String> supLines = FileHandler.readSupervisorLines();
        boolean found = false;
        for (String line : supLines) {
            String[] p = line.split(",", -1);
            if (p.length >= 1 && p[0].equals(supId)) {
                sb.append("ID: ").append(p[0]).append("\n");
                if (p.length > 1) sb.append("Name: ").append(p[1]).append("\n");
                if (p.length > 2) sb.append("Email: ").append(p[2]).append("\n");
                if (p.length > 3) sb.append("Dept: ").append(p[3]).append("\n");
                found = true;
                break;
            }
        }
        if (!found) sb.append("Supervisor record not found.\n");
    }

    sb.append("\n(Use Make Appointment to request a slot.)\n");
    textArea.setText(sb.toString());
}

private void makeAppointment() {
    String supId = currentStudent.getAssignedSupervisorId();
    if (supId == null || supId.isEmpty()) {
        JOptionPane.showMessageDialog(this, "No supervisor assigned. Contact faculty admin.", "No Supervisor", JOptionPane.WARNING_MESSAGE);
        return;
    }

    String datetime = JOptionPane.showInputDialog(this, "Enter date/time (YYYY-MM-DD HH:MM):");
    if (datetime == null || datetime.trim().isEmpty()) return;
    if (!datetime.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}")) {
        JOptionPane.showMessageDialog(this, "Invalid format. Use YYYY-MM-DD HH:MM", "Bad Input", JOptionPane.ERROR_MESSAGE);
        return;
    }

    String reason = JOptionPane.showInputDialog(this, "Enter reason for appointment:");
    if (reason == null) reason = "";

    List<appointment> list = FileHandler.readappointments();
    String id = "APT" + String.format("%03d", list.size() + 1);
    appointment a = new appointment(id, currentStudent.getUserId(), supId, datetime);
    a.setStatus("PENDING");
    a.setFeedback("");
    FileHandler.appendappointment(a);

    JOptionPane.showMessageDialog(this, "Appointment requested (pending). ID: " + id);
    showSummary();
}

private void manageAppointments() {
    List<appointment> apps = FileHandler.readappointments().stream()
            .filter(a -> a.getStudentId().equals(currentStudent.getUserId()))
            .collect(Collectors.toList());
    if (apps.isEmpty()) {
        JOptionPane.showMessageDialog(this, "No appointments found.", "Info", JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    String[] choices = apps.stream()
            .map(a -> a.getAppointmentId() + " | " + a.getDateTime() + " | " + a.getStatus())
            .toArray(String[]::new);
    String sel = (String) JOptionPane.showInputDialog(this, "Select appointment:", "Manage",
            JOptionPane.PLAIN_MESSAGE, null, choices, choices[0]);
    if (sel == null) return;

    appointment chosen = apps.get(java.util.Arrays.asList(choices).indexOf(sel));

    String[] actions = {"Cancel", "Reschedule", "Close"};
    int act = JOptionPane.showOptionDialog(this, "Action for " + chosen.getAppointmentId(), "Action",
            JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, actions, actions[0]);

    if (act == 0) chosen.setStatus("CANCELLED");
    else if (act == 1) {
        String ndt = JOptionPane.showInputDialog(this, "New date/time (YYYY-MM-DD HH:MM):", chosen.getDateTime());
        if (ndt != null && ndt.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}")) {
            chosen.setDateTime(ndt);
            chosen.setStatus("PENDING");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid date format.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
    } else return;

    List<appointment> all = FileHandler.readappointments();
    for (appointment a : all) {
        if (a.getAppointmentId().equals(chosen.getAppointmentId())) {
            a.setStatus(chosen.getStatus());
            a.setDateTime(chosen.getDateTime());
            a.setFeedback(chosen.getFeedback());
        }
    }
    FileHandler.writeAppointments(all);
    JOptionPane.showMessageDialog(this, "Updated.");
    showSummary();
}

private void viewFeedback() {
    List<appointment> apps = FileHandler.readappointments().stream()
            .filter(a -> a.getStudentId().equals(currentStudent.getUserId()) && a.getFeedback() != null && !a.getFeedback().isEmpty())
            .collect(Collectors.toList());
    if (apps.isEmpty()) {
        textArea.setText("No feedback yet.");
        return;
    }

    StringBuilder sb = new StringBuilder();
    sb.append("=== Feedback ===\n\n");
    for (appointment a : apps) {
        sb.append(a.getAppointmentId()).append(" | ").append(a.getDateTime()).append("\n")
                .append(a.getFeedback()).append("\n\n");
    }
    textArea.setText(sb.toString());
}

private void changePassword() {
    String np = JOptionPane.showInputDialog(this, "Enter new password (min 4 chars):");
    if (np == null || np.trim().length() < 4) return;

    List<Student> studs = FileHandler.readStudents();
    for (Student s : studs) if (s.getUserId().equals(currentStudent.getUserId())) s.setPassword(np);
    FileHandler.writeStudents(studs);

    List<User> users = FileHandler.readUsersAsModels1();
    for (User u : users) if (u.getUserId().equals(currentStudent.getUserId())) u.setPassword(np);
    FileHandler.writeUsers(users);

    JOptionPane.showMessageDialog(this, "Password changed. Please login again.");
    new LoginGUI().setVisible(true);
    dispose();
}

private void showSummary() {
    List<appointment> apps = FileHandler.readappointments().stream()
            .filter(a -> a.getStudentId().equals(currentStudent.getUserId()))
            .collect(Collectors.toList());
    long pending = apps.stream().filter(a -> "PENDING".equalsIgnoreCase(a.getStatus())).count();
    long approved = apps.stream().filter(a -> "APPROVED".equalsIgnoreCase(a.getStatus())).count();
    long cancelled = apps.stream().filter(a -> "CANCELLED".equalsIgnoreCase(a.getStatus())).count();

    StringBuilder sb = new StringBuilder();
    sb.append("Appointments summary for ").append(currentStudent.getName()).append("\n\n")
            .append("Total: ").append(apps.size()).append("\n")
            .append("Pending: ").append(pending).append("\n")
            .append("Approved: ").append(approved).append("\n")
            .append("Cancelled: ").append(cancelled).append("\n\n")
            .append("Detailed list:\n");

    for (appointment a : apps)
        sb.append(a.getAppointmentId()).append(" | ").append(a.getDateTime()).append(" | ").append(a.getStatus()).append("\n");

    textArea.setText(sb.toString());
}


}

