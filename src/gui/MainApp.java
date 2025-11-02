/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.*;

public class MainApp {
public static void main(String[] args) {
// Set system look & feel
try {
UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
} catch (Exception ignored) {}


    SwingUtilities.invokeLater(() -> {
        LoginGUI login = new LoginGUI();
        login.setVisible(true);
    });
}
}

