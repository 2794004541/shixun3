import java.util.Scanner;

/**
 * 学生成绩管理系统 - 主程序
 * 提供用户交互界面
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║     学生成绩管理系统 v1.0        ║");
        System.out.println("╚══════════════════════════════════╝");

        // 主菜单循环
        while (true) {
            System.out.println("\n请选择操作：");
            System.out.println("══════════════════════════════════");
            System.out.println("1. 添加学生");
            System.out.println("2. 查询学生（按学号）");
            System.out.println("3. 显示所有学生");
            System.out.println("4. 更新学生信息");
            System.out.println("5. 删除学生");
            System.out.println("6. 计算平均分统计");
            System.out.println("7. 显示成绩排名");
            System.out.println("8. 退出系统");
            System.out.println("══════════════════════════════════");
            System.out.print("请输入选择 (1-8): ");

            if (!scanner.hasNextInt()) {
                System.out.println("❌ 请输入有效的数字！");
                scanner.next(); // 清除无效输入
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1: // 添加学生
                    addStudentMenu(scanner, manager);
                    break;

                case 2: // 查询学生
                    searchStudentMenu(scanner, manager);
                    break;

                case 3: // 显示所有学生
                    displayAllStudents(manager);
                    break;

                case 4: // 更新学生
                    updateStudentMenu(scanner, manager);
                    break;

                case 5: // 删除学生
                    deleteStudentMenu(scanner, manager);
                    break;

                case 6: // 计算平均分
                    manager.calculateAverageScores();
                    break;

                case 7: // 显示排名
                    manager.showScoreRanking();
                    break;

                case 8: // 退出
                    System.out.println("\n感谢使用学生成绩管理系统，再见！");
                    scanner.close();
                    return;

                default:
                    System.out.println("❌ 无效的选择，请重新输入（1-8）");
            }
        }
    }

    // 添加学生菜单
    private static void addStudentMenu(Scanner scanner, StudentManager manager) {
        System.out.println("\n=== 添加新学生 ===");
        System.out.print("姓名: ");
        String name = scanner.nextLine();
        System.out.print("性别 (男/女): ");
        String gender = scanner.nextLine();
        System.out.print("班级: ");
        String className = scanner.nextLine();
        System.out.print("高等数学成绩: ");
        double mathScore = scanner.nextDouble();
        System.out.print("Java程序设计成绩: ");
        double javaScore = scanner.nextDouble();
        scanner.nextLine(); // 消耗换行符

        Student student = new Student(name, gender, className, mathScore, javaScore);
        if (manager.addStudent(student)) {
            System.out.println("✅ 学生添加成功！学号: " + student.getId());
        } else {
            System.out.println("❌ 学生添加失败！");
        }
    }

    // 查询学生菜单
    private static void searchStudentMenu(Scanner scanner, StudentManager manager) {
        System.out.print("\n请输入要查询的学生学号: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符

        Student student = manager.getStudentById(id);
        if (student != null) {
            System.out.println("\n✅ 查询结果：");
            System.out.println("══════════════════════════════════");
            System.out.println(student.toString());
            System.out.println("══════════════════════════════════");
        } else {
            System.out.println("❌ 未找到学号为 " + id + " 的学生");
        }
    }

    // 显示所有学生
    private static void displayAllStudents(StudentManager manager) {
        System.out.println("\n=== 所有学生信息 ===");
        System.out.println("══════════════════════════════════════════════════════════════════════════════");
        for (Student student : manager.getAllStudents()) {
            System.out.println(student.toString());
        }
        System.out.println("══════════════════════════════════════════════════════════════════════════════");
    }

    // 更新学生菜单
    private static void updateStudentMenu(Scanner scanner, StudentManager manager) {
        System.out.print("\n请输入要更新的学生学号: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符

        Student student = manager.getStudentById(id);
        if (student == null) {
            System.out.println("❌ 该学生不存在！");
            return;
        }

        System.out.println("当前信息: " + student.toString());
        System.out.println("\n请填写新信息（直接回车保持原值）:");

        System.out.print("姓名 [" + student.getName() + "]: ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) student.setName(name);

        System.out.print("性别 [" + student.getGender() + "]: ");
        String gender = scanner.nextLine();
        if (!gender.isEmpty()) student.setGender(gender);

        System.out.print("班级 [" + student.getClassName() + "]: ");
        String className = scanner.nextLine();
        if (!className.isEmpty()) student.setClassName(className);

        System.out.print("高数成绩 [" + student.getMathScore() + "]: ");
        String mathStr = scanner.nextLine();
        if (!mathStr.isEmpty()) student.setMathScore(Double.parseDouble(mathStr));

        System.out.print("Java成绩 [" + student.getJavaScore() + "]: ");
        String javaStr = scanner.nextLine();
        if (!javaStr.isEmpty()) student.setJavaScore(Double.parseDouble(javaStr));

        if (manager.updateStudent(student)) {
            System.out.println("✅ 学生信息更新成功！");
        } else {
            System.out.println("❌ 更新失败！");
        }
    }

    // 删除学生菜单
    private static void deleteStudentMenu(Scanner scanner, StudentManager manager) {
        System.out.print("\n请输入要删除的学生学号: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符

        System.out.print("确认删除学号为 " + id + " 的学生？(Y/N): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("Y")) {
            if (manager.deleteStudent(id)) {
                System.out.println("✅ 学生删除成功！");
            } else {
                System.out.println("❌ 删除失败，该学生可能不存在！");
            }
        } else {
            System.out.println("已取消删除操作");
        }
    }
}