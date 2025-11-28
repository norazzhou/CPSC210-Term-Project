package ui;

import model.Event;
import model.EventLog;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
// Add a window listener to print EventLog on exit
public class LogPrinter extends WindowAdapter {

    @Override
    public void windowClosing(WindowEvent e) {
        System.out.println("\n=== EVENT LOG ===");
        for (Event event : EventLog.getInstance()) {
            System.out.println(event);
            System.out.println("----------------------");
        }
        System.exit(0);
    }
}
