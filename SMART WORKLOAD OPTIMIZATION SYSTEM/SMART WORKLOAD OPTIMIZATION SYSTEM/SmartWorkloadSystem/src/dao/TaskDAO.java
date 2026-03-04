package dao;

import java.sql.*;
import model.Task;
import util.DBConnection;

public class TaskDAO {

    // 1️⃣ ADD Task
    public void addTask(Task task) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO tasks (title, complexity, priority, deadline, status, required_skill) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, task.getTitle());
            ps.setString(2, task.getComplexity());
            ps.setString(3, task.getPriority());
            ps.setDate(4, task.getDeadline());
            ps.setString(5, task.getStatus());
            ps.setString(6, task.getRequiredSkill());

            ps.executeUpdate();
            System.out.println("Task Added Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2️⃣ VIEW Tasks
    public void viewTasks() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM tasks";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("task_id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getString("complexity") + " | " +
                        rs.getString("priority") + " | " +
                        rs.getDate("deadline") + " | " +
                        rs.getString("status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3️⃣ UPDATE Task
    public void updateTask(Task task) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE tasks SET title=?, complexity=?, priority=?, deadline=?, status=? WHERE task_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, task.getTitle());
            ps.setString(2, task.getComplexity());
            ps.setString(3, task.getPriority());
            ps.setDate(4, task.getDeadline());
            ps.setString(5, task.getStatus());
            ps.setInt(6, task.getTaskId());

            ps.executeUpdate();
            System.out.println("Task Updated Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 4️⃣ DELETE Task
    public void deleteTask(int taskId) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM tasks WHERE task_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, taskId);
            ps.executeUpdate();

            System.out.println("Task Deleted Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}