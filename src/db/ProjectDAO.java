package db;

import model.Project;
import java.sql.*;
import java.util.*;

public class ProjectDAO {

    // ADD TASK
    public static void addTask(String title, int deadline, double revenue) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO projects (title, deadline, revenue) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, title);
        ps.setInt(2, deadline);
        ps.setDouble(3, revenue);
        ps.executeUpdate();
        System.out.println("✅ Task added successfully");
    }

    // VIEW TASKS
    public static List<Project> fetchProjects() throws Exception {
        List<Project> list = new ArrayList<>();
        Connection con = DBConnection.getConnection();
        String sql = "SELECT project_id, title, deadline, revenue FROM projects";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(new Project(
                    rs.getInt("project_id"),
                    rs.getString("title"),
                    rs.getInt("deadline"),
                    rs.getDouble("revenue")
            ));
        }
        return list;
    }

    // DELETE TASK
    public static void deleteTask(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "DELETE FROM projects WHERE project_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("✅ Task deleted");
        else
            System.out.println("❌ Task not found");
    }
}