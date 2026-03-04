package dao;

import java.sql.*;
import model.Employee;
import util.DBConnection;

public class EmployeeDAO {

    // 1️⃣ ADD Employee
    public void addEmployee(Employee emp) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO employees(name, department, capacity, performance_rating) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDepartment());
            ps.setInt(3, emp.getCapacity());
            ps.setDouble(4, emp.getPerformanceRating());

            ps.executeUpdate();
            System.out.println("Employee Added Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2️⃣ VIEW Employees
    public void viewEmployees() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM employees";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("department") + " | " +
                        rs.getInt("capacity") + " | " +
                        rs.getDouble("performance_rating")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3️⃣ UPDATE Employee
    public void updateEmployee(Employee emp) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE employees SET name=?, department=?, capacity=?, performance_rating=? WHERE emp_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDepartment());
            ps.setInt(3, emp.getCapacity());
            ps.setDouble(4, emp.getPerformanceRating());
            ps.setInt(5, emp.getEmpId());

            ps.executeUpdate();
            System.out.println("Employee Updated Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 4️⃣ DELETE Employee
    public void deleteEmployee(int empId) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM employees WHERE emp_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, empId);
            ps.executeUpdate();

            System.out.println("Employee Deleted Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}