package com.studentmanagementsystem.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.studentmanagementsystem.model.Student;
import com.studentmanagementsystem.util.DatabaseManager;

public class StudentDAO {

    // 1️⃣ INSERT student into database
    public void addStudent(Student student) {

        String sql = "INSERT INTO students(name, email, course) VALUES (?, ?, ?)";

        try (
            Connection con = DatabaseManager.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());

            ps.executeUpdate();
            System.out.println("Student added successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2️⃣ READ all students from database
    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (
            Connection con = DatabaseManager.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)
        ) {
            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setCourse(rs.getString("course"));

                students.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }

    // 3️⃣ DELETE student by ID
    public void deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id = ?";

        try (
            Connection con = DatabaseManager.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Student deleted successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
