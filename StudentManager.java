import java.util.ArrayList;
import java.io.*;
import java.util.Scanner;
public class StudentManager {

    private ArrayList<Student> students;
    private final String FILE_NAME = "students.txt";

    public StudentManager() {
        students = new ArrayList<>();
        loadFromFile();
    }

    // =========================
    // Add Student
    // =========================
    public boolean addStudent(Student s) {

        if (findStudent(s.getId()) != null)
            return false;

        students.add(s);
        saveToFile();
        return true;
    }

    // =========================
    // Find Student
    // =========================
    public Student findStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id)
                return s;
        }
        return null;
    }

    // =========================
    // Delete Student
    // =========================
    public boolean deleteStudent(int id) {

        Student s = findStudent(id);

        if (s == null)
            return false;

        students.remove(s);
        saveToFile();
        return true;
    }

    // =========================
    // Update Student
    // =========================
    public boolean updateStudentName(int id, String newName) {

    Student s = findStudent(id);

    if (s == null)
        return false;

    s.setName(newName);
    saveToFile();
    return true;
}

    // =========================
    // List Students
    // =========================
    public void listStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            s.printInfo();
            System.out.println("----------------------");
        }
    }

    // =========================
    // Save To File
    // =========================
    private void saveToFile() {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Student s : students) {

                writer.write(s.getName() + "," + s.getId() + ",");

                ArrayList<Double> grades = s.getGrades();

                for (int i = 0; i < grades.size(); i++) {

                    writer.write(grades.get(i).toString());

                    if (i < grades.size() - 1)
                        writer.write(";");
                }

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

        public void saveAfterExternalUpdate() {
        saveToFile();
        }

    // =========================
    // Load From File
    // =========================
    private void loadFromFile() {

        File file = new File(FILE_NAME);

        if (!file.exists())
            return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 2)
                    continue;

                String name = parts[0];
                int id = Integer.parseInt(parts[1]);

                Student s = new Student(name, id);

                if (parts.length > 2 && !parts[2].isEmpty()) {

                    String[] grades = parts[2].split(";");

                    for (String g : grades)
                        s.addGrade(Double.parseDouble(g));
                }

                students.add(s);
            }

        } catch (IOException e) {
            System.out.println("Error loading file.");
        }
    }
}