/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import models.User;
import javax.swing.*;



public abstract class Dashboard extends JFrame {
protected User currentUser;


public Dashboard(User user) {
    this.currentUser = user;
}

// Abstract method: each subclass must implement its own dashboard loading
public abstract void loadDashboard();


}
