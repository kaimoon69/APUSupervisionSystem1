/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.Date;

public class appointment {
private String studentName;
private String supervisorName;
private Date date;
private String timeslot;


public appointment(String studentName, String supervisorName, Date date, String timeslot) {
    this.studentName = studentName;
    this.supervisorName = supervisorName;
    this.date = date;
    this.timeslot = timeslot;
}

// Getters and setters
public String getStudentName() { return studentName; }
public String getSupervisorName() { return supervisorName; }
public Date getDate() { return date; }
public String getTimeslot() { return timeslot; }

public void setStudentName(String studentName) { this.studentName = studentName; }
public void setSupervisorName(String supervisorName) { this.supervisorName = supervisorName; }
public void setDate(Date date) { this.date = date; }
public void setTimeslot(String timeslot) { this.timeslot = timeslot; }


}
