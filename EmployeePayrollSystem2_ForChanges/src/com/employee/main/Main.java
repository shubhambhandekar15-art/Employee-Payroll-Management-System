package com.employee.main;

import com.employee.controller.MainController;

/**
 * Application entry point.
 * Run this class (right-click -> Run As -> Java Application in Eclipse/IntelliJ),
 * or from the command line - see README.md for exact javac/java commands.
 */
public class Main {

    public static void main(String[] args) {
        MainController controller = new MainController();
        controller.run();
    }
}
