package ui;

import javax.swing.*;
import java.awt.*;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class Main {
    public static void main(String[] args) {
        JWindow splash = new JWindow();

        ImageIcon icon = new ImageIcon("data/splash.png");
        JLabel label = new JLabel(icon);
        splash.getContentPane().add(label);

        splash.setSize(icon.getIconWidth(), icon.getIconHeight());
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screen.width - splash.getSize().width) / 2;
        int y = (screen.height - splash.getSize().height) / 2;
        splash.setLocation(x, y);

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