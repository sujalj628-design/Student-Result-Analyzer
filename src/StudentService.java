import java.util.ArrayList;

public class StudentService {
    private ArrayList<Student> students;

    public StudentService(ArrayList<Student> students) {
        this.students = students;
    }

    public void displayAllStudents() {
        int count=1;
        for (Student s : students) {
            System.out.println(count+(" :")+s.getName());
            count++;
        }
    }

    public void searchByName(String name) {
        boolean found=false;
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                found=true;
                System.out.println("NAME : " + s.getName());
                System.out.println("REGISTRATION NUMBER : " + s.getRegdNo());
                System.out.println("MATHEMATICS GRADE : " + s.getMathematicsGrade());
                System.out.println("PHYSIC GRADE : " + s.getPhysicsGrade());
                System.out.println("PHYSIC LAB GRADE : " + s.getPhysicsLabGrade());
                System.out.println("PROGRAMMING WITH C GRADE : " + s.getProgrammingLanguageUsingCGrade());
                System.out.println("PROGRAMMING WITH C LAB GRADE : " + s.getProgrammingLanguageUsingCLabGrade());
                System.out.println("BASIC ELECTRONIC ENGINEERING GRADE : " + s.getBasicElectronicEngineeringGrade());
                System.out.println("BASIC ELECTRONIC ENGINEERING LAB GRADE : " + s.getBasicElectronicEngineeringLabGrade());
                System.out.println("BASIC MECHANICAL ENGINEERING GRADE : " + s.getBasicMechanicalEngineeringGrade());
                System.out.println("BASIC MECHANICAL ENGINEERING LAB GRADE : " + s.getBasicMechanicalEngineeringLabGrade());
                System.out.println("WORKSHOP GRADE : " + s.getWorkshopPracticeGrade());
                System.out.println("SGPA : " + s.getSGPA());
                System.out.println("CGPA : " + s.getCGPA());
                break;
            }
        }
        if(!found){
            System.out.println("NO STUDENT FOUNDED");
        }
    }

    public void searchByRegistrationNumber(String number) {
        boolean found=false;
        for (Student s : students) {
            if (s.getRegdNo().equalsIgnoreCase(number)) {
                found=true;
                System.out.println("NAME : " + s.getName());
                System.out.println("REGISTRATION NUMBER : " + s.getRegdNo());
                System.out.println("MATHEMATICS GRADE : " + s.getMathematicsGrade());
                System.out.println("PHYSIC GRADE : " + s.getPhysicsGrade());
                System.out.println("PHYSIC LAB GRADE : " + s.getPhysicsLabGrade());
                System.out.println("PROGRAMMING WITH C GRADE : " + s.getProgrammingLanguageUsingCGrade());
                System.out.println("PROGRAMMING WITH C LAB GRADE : " + s.getProgrammingLanguageUsingCLabGrade());
                System.out.println("BASIC ELECTRONIC ENGINEERING GRADE : " + s.getBasicElectronicEngineeringGrade());
                System.out.println("BASIC ELECTRONIC ENGINEERING LAB GRADE : " + s.getBasicElectronicEngineeringLabGrade());
                System.out.println("BASIC MECHANICAL ENGINEERING GRADE : " + s.getBasicMechanicalEngineeringGrade());
                System.out.println("BASIC MECHANICAL ENGINEERING LAB GRADE : " + s.getBasicMechanicalEngineeringLabGrade());
                System.out.println("WORKSHOP GRADE : " + s.getWorkshopPracticeGrade());
                System.out.println("SGPA : " + s.getSGPA());
                System.out.println("CGPA : " + s.getCGPA());
                break;
            }
        }
        if(!found){
            System.out.println("REGISTRATION NUMBER NOT FOUNDED");
        }
    }

    public void getTopper() {
        Student topper = students.get(0);
        for (Student s : students) {
            if (s.getSGPA() > topper.getSGPA()) {
                topper = s;
            }
        }
        System.out.println("=====TOPPER OF THE SEMESTER=====");
        System.out.println("NAME : " + topper.getName());
        System.out.println("REGISTRATION NUMBER : " + topper.getRegdNo());
        System.out.println("SGPA : " + topper.getSGPA());
        System.out.println("CGPA : " + topper.getCGPA());
    }

    public void getLowestSGPA() {
        Student lowest = students.get(0);
        for (Student s : students) {
            if (s.getSGPA() < lowest.getSGPA()) {
                lowest = s;
            }
        }
        System.out.println("=====LOWEST CGPA=====");
        System.out.println("NAME : " + lowest.getName());
        System.out.println("REGISTRATION NUMBER : " + lowest.getRegdNo());
        System.out.println("SGPA : " + lowest.getSGPA());
        System.out.println("CGPA : " + lowest.getCGPA());
    }

    public void averageCGPA_SGPA() {
        float CGPA = 0;
        float SGPA = 0;
        int count = 0;
        for (Student s : students) {
            CGPA += s.getCGPA();
            SGPA += s.getSGPA();
            count++;
        }
        System.out.println("AVERAGE CGPA OF THE CLASS : " + (CGPA / count));
        System.out.println("AVERAGE SGPA OF THE CLASS : " + (SGPA / count));
    }

    public void avobeSgpa(double sgpa) {
//        boolean found= false;
        System.out.println("STUDENT GREATER THEN "+sgpa+" SGPA");
        int count=0;
        for(Student s: students){
            if (sgpa<=s.getSGPA()){
                count++;
                System.out.println(count+(" : ")+s.getName());
//              found=true;
            }
        }

    }

}
