/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q2;

/**
 *
 * @author root
 */
public class Main {
     public static void main(String[] args) {
        // Ensures the GUI is created on the Event Dispatch Thread (standard Swing practice)
        javax.swing.SwingUtilities.invokeLater(() -> {
            new AddressBookApp().setVisible(true);
        });
    }
}
