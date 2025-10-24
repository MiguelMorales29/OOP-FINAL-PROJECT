package main;

import gui.MainFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Use SwingUtilities to ensure thread safety
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                createAndShowGUI();
            }
        });
    }
    
    private static void createAndShowGUI() {
        System.out.println("Starting Journal & Co. Inventory System...");
        
        // Create and show the main application window
        MainFrame mainFrame = new MainFrame();
        mainFrame.setVisible(true);
    }
}