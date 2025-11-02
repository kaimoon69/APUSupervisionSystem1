/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

public class Student extends User {
private String studentId;
private String intake;
private String program;
private String assignedSupervisorId = "";

public Student(String userId, String password, String name, String email,
               String studentId, String intake, String program) {
    super(userId, password, name, email, "STUDENT");
    this.studentId = studentId;
    this.intake = intake;
    this.program = program;
}

public String getStudentId() {
    return studentId;
}

public void setStudentId(String studentId) {
    this.studentId = studentId;
}

public String getIntake() {
    return intake;
}

public void setIntake(String intake) {
    this.intake = intake;
}

public String getProgram() {
    return program;
}

public void setProgram(String program) {
    this.program = program;
}

public String getAssignedSupervisorId() {
    return assignedSupervisorId;
}

public void setAssignedSupervisorId(String assignedSupervisorId) {
    this.assignedSupervisorId = assignedSupervisorId;
}

}

