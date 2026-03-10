import java.util.ArrayList;

class Student {
    private int id;
    private String name;
    private String gender;
    private String skill;
    private String course;

    public Student(int id, String name, String gender, String skill, String course) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.skill = skill;
        this.course = course;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public String getSkill() { return skill; }
    public String getCourse() { return course; }

    @Override
    public String toString() {
        return id + " - " + name + " - " + gender + " - " + skill + " - " + course;
    }
}

public class StudentManager {
    private static ArrayList<Student> students = new ArrayList<>();

    public static boolean addStudent(Student student) {
        for (Student s : students) {
            if (s.getId() == student.getId()) {
                System.out.println("This is a duplicate ID! Student not added!");
                return false;
            }
        }
        students.add(student);
        System.out.println("Student added: " + student);
        return true;
    }

    public static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    public static void deleteStudent(int id) {
        students.removeIf(s -> s.getId() == id);
        System.out.println("Student with ID " + id + " was deleted.");
    }

    public static void main(String[] args) {
        addStudent(new Student(1, "Alice", "Female", "Java", "BSc"));
        addStudent(new Student(2, "Bob", "Male", "Python", "BIT"));
        addStudent(new Student(1, "Charlie", "Male", "C++", "BBA"));

        viewStudents();

        deleteStudent(2);
        viewStudents();
    }
}