import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * 学生管理类
 * 实现对学生信息的增删改查操作
 */
public class StudentManager {

    // 1. 添加学生
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (name, gender, class, math_score, java_score) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getGender());
            pstmt.setString(3, student.getClassName());
            pstmt.setDouble(4, student.getMathScore());
            pstmt.setDouble(5, student.getJavaScore());

            int rows = pstmt.executeUpdate();

            // 获取自增的ID
            if (rows > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    student.setId(rs.getInt(1));
                }
            }

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ 添加学生失败: " + e.getMessage());
            return false;
        }
    }

    // 2. 根据ID查询学生
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClassName(rs.getString("class"));
                student.setMathScore(rs.getDouble("math_score"));
                student.setJavaScore(rs.getDouble("java_score"));
                return student;
            }

        } catch (SQLException e) {
            System.out.println("❌ 查询学生失败: " + e.getMessage());
        }
        return null;
    }

    // 3. 获取所有学生
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClassName(rs.getString("class"));
                student.setMathScore(rs.getDouble("math_score"));
                student.setJavaScore(rs.getDouble("java_score"));
                students.add(student);
            }

        } catch (SQLException e) {
            System.out.println("❌ 获取学生列表失败: " + e.getMessage());
        }
        return students;
    }

    // 4. 删除学生
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ 删除学生失败: " + e.getMessage());
            return false;
        }
    }

    // 5. 更新学生信息
    public boolean updateStudent(Student student) {
        String sql = "UPDATE students SET name=?, gender=?, class=?, math_score=?, java_score=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getGender());
            pstmt.setString(3, student.getClassName());
            pstmt.setDouble(4, student.getMathScore());
            pstmt.setDouble(5, student.getJavaScore());
            pstmt.setInt(6, student.getId());

            int rows = pstmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ 更新学生失败: " + e.getMessage());
            return false;
        }
    }

    // 6. 计算各科平均分
    public void calculateAverageScores() {
        String sql = "SELECT AVG(math_score) as avg_math, AVG(java_score) as avg_java, COUNT(*) as total FROM students";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                double avgMath = rs.getDouble("avg_math");
                double avgJava = rs.getDouble("avg_java");
                int total = rs.getInt("total");

                System.out.println("========== 成绩统计 ==========");
                System.out.printf("学生总数: %d 人\n", total);
                System.out.printf("高等数学平均分: %.2f\n", avgMath);
                System.out.printf("Java程序设计平均分: %.2f\n", avgJava);
                System.out.printf("两门课总平均分: %.2f\n", (avgMath + avgJava) / 2);
                System.out.println("=============================");
            }

        } catch (SQLException e) {
            System.out.println("❌ 计算平均分失败: " + e.getMessage());
        }
    }

    // 7. 查询成绩排名
    public void showScoreRanking() {
        String sql = "SELECT name, (math_score + java_score)/2 as avg_score FROM students ORDER BY avg_score DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("========== 成绩排名 ==========");
            int rank = 1;
            while (rs.next()) {
                System.out.printf("第%d名: %-5s | 平均分: %.2f\n",
                        rank++, rs.getString("name"), rs.getDouble("avg_score"));
            }
            System.out.println("=============================");

        } catch (SQLException e) {
            System.out.println("❌ 查询排名失败: " + e.getMessage());
        }
    }

    // 测试方法
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("正在测试StudentManager类...");

        // 测试1：计算平均分
        System.out.println("\n1. 测试平均分计算：");
        manager.calculateAverageScores();

        // 测试2：显示所有学生
        System.out.println("\n2. 测试显示所有学生：");
        List<Student> students = manager.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("数据库中暂无学生数据");
        } else {
            for (Student s : students) {
                System.out.println(s.toString());
            }
        }

        scanner.close();
    }
}