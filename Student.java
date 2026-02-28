import java.util.ArrayList;

public class Student {

    private String name;
    private int id;
    private ArrayList<Double> grades;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
        this.grades = new ArrayList<>();
    }

    public void addGrade(double grade) {
        grades.add(grade);
    }
    public void setId(int id) {
    if (id <= 0)    
        throw new IllegalArgumentException("Invalid ID");           
    this.id = id;
    }   
    public int getId() {
        return id;
    }

    public void setName(String name) {
    if (name == null || name.isBlank())
        throw new IllegalArgumentException("Invalid name");

    this.name = name;
}
    
    public String getName() {
    return name;
    }

    public ArrayList<Double> getGrades() {
    return grades;
    }
    
    public void clearGrades() {
    grades.clear();
}

    public double calcAvg() {
        if (grades.isEmpty()) return 0;

        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        return sum / grades.size();
    }

    public void printInfo() {
        double avg = calcAvg();
         System.out.println("===============") ;
        System.out.println("Name: " + name);
        System.out.println("Id: " + id);
        System.out.println("Subjects: " + grades.size());
        System.out.println("Average: " + avg);
        System.out.println(avg >= 50 ? "Pass" : "Fail");
         System.out.println("===============") ;
    }
}