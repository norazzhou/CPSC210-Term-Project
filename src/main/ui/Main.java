package ui;

import javax.swing.*;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class Main {
    public static void main(String[] args) {
        JWindow splash = new JWindow();

        ImageIcon image = new ImageIcon("data/splash.png");
        JLabel label = new JLabel(image);
        splash.getContentPane().add(label);

        splash.pack();
        splash.setLocationRelativeTo(null);
        splash.setVisible(true);

        try {
            Thread.sleep(2000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        splash.dispose();

        new RecipeAppGUI();
    }
}