/**
 * 学生实体类
 * 对应数据库中的students表
 */
public class Student {
    // 属性
    private int id;           // 学号
    private String name;      // 姓名
    private String gender;    // 性别
    private String className; // 班级
    private double mathScore; // 高数成绩
    private double javaScore; // Java成绩

    // 构造方法
    public Student() {}

    public Student(String name, String gender, String className,
                   double mathScore, double javaScore) {
        this.name = name;
        this.gender = gender;
        this.className = className;
        this.mathScore = mathScore;
        this.javaScore = javaScore;
    }

    // Getter和Setter方法
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public double getMathScore() { return mathScore; }
    public void setMathScore(double mathScore) { this.mathScore = mathScore; }

    public double getJavaScore() { return javaScore; }
    public void setJavaScore(double javaScore) { this.javaScore = javaScore; }

    // 计算平均分
    public double getAverageScore() {
        return (mathScore + javaScore) / 2.0;
    }

    // 获取成绩等级
    public String getGrade() {
        double avg = getAverageScore();
        if (avg >= 90) return "优秀";
        else if (avg >= 80) return "良好";
        else if (avg >= 70) return "中等";
        else if (avg >= 60) return "及格";
        else return "不及格";
    }

    // 显示学生信息
    @Override
    public String toString() {
        return String.format("学号: %d | 姓名: %-5s | 性别: %s | 班级: %-10s | 高数: %5.1f | Java: %5.1f | 平均分: %5.1f | 等级: %s",
                id, name, gender, className, mathScore, javaScore, getAverageScore(), getGrade());
    }

    // 测试方法
    public static void main(String[] args) {
        Student stu = new Student("张三", "男", "计算机2023-1班", 85.5, 92.0);
        stu.setId(1001);
        System.out.println("学生信息：");
        System.out.println(stu.toString());
    }
}