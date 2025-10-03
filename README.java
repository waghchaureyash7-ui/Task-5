import java.util.*;
class Student {
    int rollNo;
    String name, grade;
    Student(int rollNo, String name, String grade) {
        this.rollNo = rollNo;
        this.name = name;
        this.grade = grade;
    }
    public String toString() {
        return rollNo + " - " + name + " (" + grade + ")";
    }
}
class StudentManagementSystem {
    ArrayList<Student> students = new ArrayList<>();
    void addStudent(Student s) { students.add(s); }
    void removeStudent(int rollNo) {
        students.removeIf(s -> s.rollNo == rollNo);
    }
    Student searchStudent(int rollNo) {
        for (Student s : students) if (s.rollNo == rollNo) return s;
        return null;
    }
    void displayAll() {
        if (students.isEmpty()) System.out.println("No students found.");
        for (Student s : students) System.out.println(s);
    }
}
public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();
        while (true) {
            System.out.println("\n1.Add 2.Remove 3.Search 4.Display 5.Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.print("RollNo: "); int r = sc.nextInt(); sc.nextLine();
                    System.out.print("Name: "); String n = sc.nextLine();
                    System.out.print("Grade: "); String g = sc.nextLine();
                    sms.addStudent(new Student(r, n, g)); break;
                case 2:
                    System.out.print("RollNo to remove: "); sms.removeStudent(sc.nextInt()); break;
                case 3:
                    System.out.print("RollNo to search: "); 
                    Student s = sms.searchStudent(sc.nextInt());
                    System.out.println(s == null ? "Not found" : s); break;
                case 4: sms.displayAll(); break;
                case 5: System.out.println("Bye!"); return;
                default: System.out.println("Invalid!");
            }
        }
    }
}
# Task-5
CODSOFT 
