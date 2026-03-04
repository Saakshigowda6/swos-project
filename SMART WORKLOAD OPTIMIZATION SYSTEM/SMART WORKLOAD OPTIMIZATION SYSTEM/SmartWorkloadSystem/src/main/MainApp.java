package main;

import java.sql.Date;
import java.util.Scanner;

import dao.UserDAO;
import dao.EmployeeDAO;
import dao.TaskDAO;
import dao.SkillDAO;
import dao.AssignmentDAO;

import model.User;
import model.Employee;
import model.Task;
import model.Skill;
import model.Assignment;


public class MainApp {

    static Scanner sc = new Scanner(System.in);
    static UserDAO userDAO = new UserDAO();
    static EmployeeDAO employeeDAO = new EmployeeDAO();
    static TaskDAO taskDAO = new TaskDAO();
    static SkillDAO skillDAO = new SkillDAO();
    static AssignmentDAO assignmentDAO = new AssignmentDAO();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== SMART WORKLOAD OPTIMIZATION SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    register();
                    break;

                case 2:
                    if (login()) {
                        mainMenu();
                    } else {
                        System.out.println("Invalid Credentials ❌");
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }

    // REGISTER
    public static void register() {
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Role: ");
        String role = sc.nextLine();

        User user = new User(username, password, role);
        userDAO.registerUser(user);
    }

    // LOGIN
    public static boolean login() {
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        return userDAO.login(username, password);
    }

    // MAIN MENU
    public static void mainMenu() {

        while (true) {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Employee Management");
            System.out.println("2. Task Management");
            System.out.println("3. Skill Management");
            System.out.println("4. Assignment Management");
            System.out.println("5. Reports (JOIN Queries)");
            System.out.println("6. Logout");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    employeeMenu();
                    break;

                case 2:
                    taskMenu();
                    break;

                case 3:
                    skillMenu();
                    break;

                case 4:
                    assignmentMenu();
                    break;

                case 5:
                    reportsMenu();
                    break;

                case 6:
                    return;
            }
        }
    }

    // EMPLOYEE MENU
    public static void employeeMenu() {

        System.out.println("\n1. Add Employee");
        System.out.println("2. View Employees");
        System.out.println("3. Delete Employee");
        System.out.print("Choose option: ");
        int ch = sc.nextInt();
        sc.nextLine();

        switch (ch) {
            case 1:
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Department: ");
                String dept = sc.nextLine();
                System.out.print("Capacity: ");
                int cap = sc.nextInt();
                System.out.print("Performance Rating: ");
                double rating = sc.nextDouble();

                Employee emp = new Employee(name, dept, cap, rating);
                employeeDAO.addEmployee(emp);
                break;

            case 2:
                employeeDAO.viewEmployees();
                break;

            case 3:
                System.out.print("Enter Employee ID to delete: ");
                int id = sc.nextInt();
                employeeDAO.deleteEmployee(id);
                break;
        }
    }

    // TASK MENU
    public static void taskMenu() {

        System.out.println("\n1. Add Task");
        System.out.println("2. View Tasks");
        System.out.print("Choose option: ");
        int ch = sc.nextInt();
        sc.nextLine();

        switch (ch) {
            case 1:
                System.out.print("Title: ");
                String title = sc.nextLine();
                System.out.print("Complexity: ");
                String comp = sc.nextLine();
                System.out.print("Priority: ");
                String prio = sc.nextLine();
                System.out.print("Deadline (YYYY-MM-DD): ");
                String date = sc.nextLine();
                System.out.print("Status: ");
                String status = sc.nextLine();
                System.out.print("Enter Required Skill: ");
                String requiredSkill = sc.nextLine();

                // Create object FIRST
                Task task = new Task(title, comp, prio, Date.valueOf(date), status);

                // THEN set required skill
                task.setRequiredSkill(requiredSkill);

                taskDAO.addTask(task);
                break;

            case 2:
                taskDAO.viewTasks();
                break;
        }
    }

    // SKILL MENU
    public static void skillMenu() {

        System.out.println("\n1. Add Skill");
        System.out.println("2. View Skills");
        int ch = sc.nextInt();
        sc.nextLine();

        switch (ch) {
            case 1:
                System.out.print("Skill Name: ");
                String skill = sc.nextLine();
                System.out.print("Employee ID: ");
                int empId = sc.nextInt();

                Skill s = new Skill(skill, empId);
                skillDAO.addSkill(s);
                break;

            case 2:
                skillDAO.viewSkills();
                break;
        }
    }

    // ASSIGNMENT MENU
    public static void assignmentMenu() {

    	System.out.println("\n1. Assign Task");
    	System.out.println("2. View Assignments");
    	System.out.println("3. Auto Assign Task (Smart)");
        int ch = sc.nextInt();
        sc.nextLine();

        switch (ch) {
            case 1:
                System.out.print("Employee ID: ");
                int empId = sc.nextInt();
                System.out.print("Task ID: ");
                int taskId = sc.nextInt();
                sc.nextLine();
                System.out.print("Assigned Date (YYYY-MM-DD): ");
                String date = sc.nextLine();

                Assignment a = new Assignment(empId, taskId, Date.valueOf(date));
                assignmentDAO.addAssignment(a);
                break;

            case 2:
                assignmentDAO.viewAssignments();
                break;
                
            case 3:
                System.out.print("Enter Task ID for Auto Assignment: ");
                int autoTaskId = sc.nextInt();
                sc.nextLine();
                assignmentDAO.autoAssignTask(autoTaskId);
                break;
        }
    }

    // REPORTS MENU (JOIN)
    public static void reportsMenu() {

        System.out.println("\n1. View Employee Skills (JOIN)");
        System.out.println("2. View Assignment Details (JOIN)");
        int ch = sc.nextInt();
        sc.nextLine();

        switch (ch) {
            case 1:
                skillDAO.viewEmployeesWithSkills();
                break;

            case 2:
                assignmentDAO.viewAssignmentDetails();
                break;
        }
    }
}