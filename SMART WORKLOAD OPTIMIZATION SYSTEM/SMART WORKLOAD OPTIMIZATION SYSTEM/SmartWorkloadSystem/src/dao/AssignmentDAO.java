package dao;

import java.sql.*;
import model.Assignment;
import util.DBConnection;

public class AssignmentDAO {

    // 1️⃣ ADD Assignment
    public void addAssignment(Assignment assignment) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO task_assignments(emp_id, task_id, assigned_date) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, assignment.getEmpId());
            ps.setInt(2, assignment.getTaskId());
            ps.setDate(3, assignment.getAssignedDate());

            ps.executeUpdate();
            System.out.println("Task Assigned Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2️⃣ VIEW Assignments
    public void viewAssignments() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM task_assignments";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("assignment_id") + " | Employee ID: " +
                        rs.getInt("emp_id") + " | Task ID: " +
                        rs.getInt("task_id") + " | Assigned Date: " +
                        rs.getDate("assigned_date")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3️⃣ UPDATE Assignment
    public void updateAssignment(Assignment assignment) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE task_assignments SET emp_id=?, task_id=?, assigned_date=? WHERE assignment_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, assignment.getEmpId());
            ps.setInt(2, assignment.getTaskId());
            ps.setDate(3, assignment.getAssignedDate());
            ps.setInt(4, assignment.getAssignmentId());

            ps.executeUpdate();
            System.out.println("Assignment Updated Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 4️⃣ DELETE Assignment
    public void deleteAssignment(int assignmentId) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM task_assignments WHERE assignment_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, assignmentId);
            ps.executeUpdate();

            System.out.println("Assignment Deleted Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 JOIN QUERY (3 Tables)
    public void viewAssignmentDetails() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT a.assignment_id, e.name, t.title, a.assigned_date " +
                         "FROM task_assignments a " +
                         "JOIN employees e ON a.emp_id = e.emp_id " +
                         "JOIN tasks t ON a.task_id = t.task_id";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("assignment_id") + " | Employee: " +
                        rs.getString("name") + " | Task: " +
                        rs.getString("title") + " | Date: " +
                        rs.getDate("assigned_date")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void autoAssignTask(int taskId) {
        try {
            Connection con = DBConnection.getConnection();

            String taskQuery = "SELECT required_skill FROM tasks WHERE task_id = ?";
            PreparedStatement taskStmt = con.prepareStatement(taskQuery);
            taskStmt.setInt(1, taskId);
            ResultSet taskRs = taskStmt.executeQuery();

            if (!taskRs.next()) {
                System.out.println("Task not found.");
                return;
            }

            String requiredSkill = taskRs.getString("required_skill");

            String employeeQuery =
                    "SELECT e.emp_id, e.capacity, e.performance_rating, " +
                    "(SELECT COUNT(*) FROM task_assignments ta WHERE ta.emp_id = e.emp_id) as task_count " +
                    "FROM employees e " +
                    "JOIN skills s ON e.emp_id = s.emp_id " +
                    "WHERE s.skill_name = ? " +
                    "ORDER BY e.performance_rating DESC";

            PreparedStatement empStmt = con.prepareStatement(employeeQuery);
            empStmt.setString(1, requiredSkill);
            ResultSet empRs = empStmt.executeQuery();

            while (empRs.next()) {
                int empId = empRs.getInt("emp_id");
                int capacity = empRs.getInt("capacity");
                int taskCount = empRs.getInt("task_count");

                if (taskCount < capacity) {

                    String assignQuery = "INSERT INTO task_assignments (emp_id, task_id, assigned_date) VALUES (?, ?, CURDATE())";
                    PreparedStatement assignStmt = con.prepareStatement(assignQuery);
                    assignStmt.setInt(1, empId);
                    assignStmt.setInt(2, taskId);
                    assignStmt.executeUpdate();

                    System.out.println("Task Auto-Assigned to Employee ID: " + empId);
                    return;
                }
            }

            System.out.println("No suitable employee found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}