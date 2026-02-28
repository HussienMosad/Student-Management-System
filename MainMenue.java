  import java.util.Scanner;
public class MainMenue{
  private StudentManager manager = new StudentManager();
  private Student student = new Student("Default", 0);
    private Scanner cin = new Scanner(System.in);

    enum enMainMenueOption {
        eListStudent(1),
        eAddNewStudent(2),
        eFindStudent(3),
        eUpdateStudent(4),
        eDeleteStudent(5),
        eEndProgram(6);

        private final int value;

        enMainMenueOption(int value) {
            this.value = value;
        }

        public static enMainMenueOption fromValue(int value) {
            for (enMainMenueOption option : values()) {
                if (option.value == value)
                    return option;
            }
            return null;
        }
    }

    private short ReadMainMenueOption() {
        System.out.print("What Do You Want To Do [1 , 6] ? ");
        short choice = cin.nextShort();
        while (choice < 1 || choice > 6) {
            System.out.print("Invalid choice. Please enter [1 - 6]: ");
            choice = cin.nextShort();
        }
        cin.nextLine(); // consume newline
        return choice;
    }

    private void addStudent() {
        System.out.print("Enter Student Name: ");
        String name = cin.nextLine();
        student.setName(name);

        System.out.print("Enter Student ID: ");
        int id = cin.nextInt();
        student.setId(id);
        cin.nextLine();

        Student s = new Student(name, id);

        System.out.print("Enter Number of Grades: ");
        int numGrades = cin.nextInt();
         cin.nextLine();
        if (numGrades <= 0) {
            System.out.println("Number of grades must be at least 1.");
            return;
        }
       

        for (int i = 0; i < numGrades; i++) {
            System.out.print("Enter Grade " + (i + 1) + ": ");
            double grade = cin.nextDouble();
            cin.nextLine();
            s.addGrade(grade);
        }

        if (manager.addStudent(s))
            System.out.println("Student Added Successfully.");
        else
            System.out.println("Student with this ID already exists.");
    }

    private void findStudent() {
        System.out.print("Enter Student ID to Find: ");
        int id = cin.nextInt();
        cin.nextLine();

        Student s = manager.findStudent(id);

        if (s != null)
            s.printInfo();
        else
            System.out.println("Student Not Found.");
    }

    private void UpdateStudent() {

    System.out.print("Enter Student ID to Update: ");
    int id = cin.nextInt();
    cin.nextLine();

    Student s = manager.findStudent(id);

    if (s == null) {
        System.out.println("Student Not Found.");
        return;
    }

    System.out.print("Enter New Student Name: ");
    String name = cin.nextLine();

    s.setName(name);

    System.out.print("Do You Want To Update Student Grades? [y/n] ");
    String updateGrades = cin.nextLine();

    if (updateGrades.equalsIgnoreCase("y")) {

        s.clearGrades();

        System.out.print("Enter Number of Grades: ");
        int numGrades = cin.nextInt();
        cin.nextLine();

        for (int i = 0; i < numGrades; i++) {
            System.out.print("Enter Grade " + (i + 1) + ": ");
            double grade = cin.nextDouble();
            cin.nextLine();
            s.addGrade(grade);
        }
    }

    manager.saveAfterExternalUpdate(); 

    System.out.println("Student Updated Successfully.");
}
           
    private void DeleteStudent() {
        System.out.print("Enter Student ID to Delete: ");
        int id = cin.nextInt();
        cin.nextLine();

        if (manager.deleteStudent(id))
            System.out.println("Student Deleted Successfully.");
        else
            System.out.println("Student Not Found.");
    }
   
    private void PerformMainMenueOptions(enMainMenueOption Option){
        boolean Running = true ;
        switch (Option) {
            case eListStudent :
                {
                    manager.listStudents() ;
                    break;
                }
                case eAddNewStudent:
                    {
                       addStudent();
                        break;
                    }
                    case eFindStudent :
                        {
                            findStudent() ;
                            break;
                        }
                        case eUpdateStudent:
                            {
                                UpdateStudent() ;
                                break;  
                            }
                            case eDeleteStudent:
                                {
                                    DeleteStudent() ;
                                    break;  
                                }
               
                case eEndProgram:
                    {
                System.out.println("Program Ended.");
                Running = false ;
                System.exit(0);
                return;
                    }
            default:
                {
                System.out.println("Invalid choice.");
                break;
                }
        }
    }

     public void showMainMenue() {
        System.out.println("\n1. List Students");
        System.out.println("2. Add New Student");
        System.out.println("3. Find Student");      
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. End Program");
        
        PerformMainMenueOptions(enMainMenueOption.fromValue(ReadMainMenueOption())) ;
    }

}