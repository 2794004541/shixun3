import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * 数据库连接工具类
 * 功能：获取和关闭MySQL数据库连for
 */
public class DatabaseConnection {
    // 数据库连接信息
    private static final String URL = "jdbc:mysql://localhost:3306/student_management";
    private static final String USER = "root";  // 修改为您的MySQL用户名
    private static final String PASSWORD = "a2794004541";  // 修改为您的MySQL密码

    // 获取数据库连接
    public static Connection getConnection() throws SQLException {
        try {
            // 加载MySQL JDBC驱动
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL驱动未找到: " + e.getMessage());
        }

        // 建立数据库连接
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // 测试数据库连接
    public static void main(String[] args) {
        System.out.println("正在测试数据库连接...");
        try (Connection conn = getConnection()) {
            System.out.println("✅ 数据库连接成功！");
            System.out.println("数据库URL: " + URL);
            System.out.println("当前用户: " + USER);
        } catch (SQLException e) {
            System.out.println("❌ 数据库连接失败: " + e.getMessage());
            System.out.println("请检查：");
            System.out.println("1. MySQL服务是否启动");
            System.out.println("2. 用户名和密码是否正确");
            System.out.println("3. student_management数据库是否存在");
        }
    }
}