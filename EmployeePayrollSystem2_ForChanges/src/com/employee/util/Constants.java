package com.employee.util;

/** Central place for application-wide constant values. */
public final class Constants {

    private Constants() {
       
    }

    // --- Database ---
    public static final String DB_URL = "jdbc:mysql://localhost:3306/employee_payroll_db?useSSL=false&serverTimezone=UTC";
    public static final String DB_USER = "root";
    public static final String DB_PASSWORD = "root"; 

    // --- File paths ---
    public static final String DATA_DIR = "data";
    public static final String EMPLOYEE_DIR = DATA_DIR + "/employees";
    public static final String ATTENDANCE_DIR = DATA_DIR + "/attendance";
    public static final String PAYROLL_DIR = DATA_DIR + "/payroll";
    public static final String REPORTS_DIR = DATA_DIR + "/reports";
    public static final String LOGS_DIR = DATA_DIR + "/logs";
    public static final String BACKUP_DIR = DATA_DIR + "/backup";

    public static final String LOG_FILE = LOGS_DIR + "/application.log";
    public static final String BACKUP_FILE = BACKUP_DIR + "/backup.ser";

    // --- Login ---
    public static final int MAX_LOGIN_ATTEMPTS = 3;

    // --- Email (fill in with real values before using Module 10) ---
    public static final String SMTP_HOST = "smtp.gmail.com";
    public static final String SMTP_PORT = "587";
    public static final String EMAIL_FROM = "omkalokhe105@gmail.com";
    public static final String EMAIL_PASSWORD = "mywl ocqm biff vggl";   //fpqe jied tcfr aehq

    // --- Company info for payslip ---
    public static final String COMPANY_NAME = "Employee Payroll Pvt Ltd";
}
