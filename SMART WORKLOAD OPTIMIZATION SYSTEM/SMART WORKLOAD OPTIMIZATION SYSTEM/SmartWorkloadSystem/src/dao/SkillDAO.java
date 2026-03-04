package dao;

import java.sql.*;
import model.Skill;
import util.DBConnection;

public class SkillDAO {

    // 1️⃣ ADD Skill
    public void addSkill(Skill skill) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO skills(skill_name, emp_id) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, skill.getSkillName());
            ps.setInt(2, skill.getEmpId());

            ps.executeUpdate();
            System.out.println("Skill Added Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2️⃣ VIEW Skills
    public void viewSkills() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM skills";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("skill_id") + " | " +
                        rs.getString("skill_name") + " | Employee ID: " +
                        rs.getInt("emp_id")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3️⃣ UPDATE Skill
    public void updateSkill(Skill skill) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE skills SET skill_name=?, emp_id=? WHERE skill_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, skill.getSkillName());
            ps.setInt(2, skill.getEmpId());
            ps.setInt(3, skill.getSkillId());

            ps.executeUpdate();
            System.out.println("Skill Updated Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 4️⃣ DELETE Skill
    public void deleteSkill(int skillId) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM skills WHERE skill_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, skillId);
            ps.executeUpdate();

            System.out.println("Skill Deleted Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 JOIN QUERY: View Employees with Skills
    public void viewEmployeesWithSkills() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT e.emp_id, e.name, e.department, s.skill_name " +
                         "FROM employees e " +
                         "JOIN skills s ON e.emp_id = s.emp_id";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("department") + " | Skill: " +
                        rs.getString("skill_name")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}