/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import models.*;
import java.io.*;
import java.util.*;

public class FileHandler {

private static final String DATA_DIR = "data";
private static final String USERS = "users.txt";
private static final String STUDENTS = "students.txt";
private static final String APPOINTMENTS = "appointments.txt";
private static final String SUPERVISORS = "supervisors.txt";

private static void ensureFiles() {
    try {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) dir.mkdirs();
        new File(dir, USERS).createNewFile();
        new File(dir, STUDENTS).createNewFile();
        new File(dir, APPOINTMENTS).createNewFile();
        new File(dir, SUPERVISORS).createNewFile();
    } catch (IOException e) {
        e.printStackTrace();
    }
}

public static String getDataPath(String name) {
    ensureFiles();
    return new File(DATA_DIR, name).getAbsolutePath();
}

public static List<User> readUsers() {
    ensureFiles();
    List<User> list = new ArrayList<>();
    File file = new File(DATA_DIR, USERS);
    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            String[] p = line.split(",", -1);
            if (p.length >= 5) list.add(new User(p[0], p[1], p[2], p[3], p[4]));
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    return list;
}

public static List<Student> readStudents() {
    ensureFiles();
    List<Student> list = new ArrayList<>();
    File file = new File(DATA_DIR, STUDENTS);
    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            String[] p = line.split(",", -1);
            if (p.length >= 7) {
                Student s = new Student(p[0], p[1], p[2], p[3], p[4], p[5], p[6]);
                if (p.length >= 8) s.setAssignedSupervisorId(p[7]);
                list.add(s);
            }
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    return list;
}

public static List<appointment> readAppointments() {
    ensureFiles();
    List<appointment> list = new ArrayList<>();
    File file = new File(DATA_DIR, APPOINTMENTS);
    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            String[] p = line.split(",", -1);
            if (p.length >= 4) {
                appointment a = new appointment(p[0], p[1], p[2], p[3]);
                if (p.length > 4) a.setStatus(p[4]);
                if (p.length > 5) a.setFeedback(p[5]);
                list.add(a);
            }
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    return list;
}

public static void writeAppointments(List<appointment> appointments) {
    ensureFiles();
    File file = new File(DATA_DIR, APPOINTMENTS);
    try (PrintWriter pw = new PrintWriter(new FileWriter(file, false))) {
        for (appointment a : appointments) {
            pw.println(String.join(",", 
                    a.getAppointmentId(),
                    a.getStudentId(),
                    a.getSupervisorId(),
                    a.getDateTime(),
                    a.getStatus() == null ? "" : a.getStatus(),
                    a.getFeedback() == null ? "" : a.getFeedback()));
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}


}

