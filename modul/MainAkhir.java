/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modul;

import javax.swing.SwingUtilities;
/**
 *
 * @author Zera
 */
public class MainAkhir {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormLaundryAkhir().setVisible(true);
            }
        });
    }
}