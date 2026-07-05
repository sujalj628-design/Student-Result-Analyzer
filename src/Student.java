public class Student {

private String regdNo;
private String name;
private String mathematicsGrade;
private String physicsGrade;
private String physicsLabGrade;
private String programmingLanguageUsingCGrade;
private String programmingLanguageUsingCLabGrade;
private String basicElectronicEngineeringGrade;
private String basicElectronicEngineeringLabGrade;
private String basicMechanicalEngineeringGrade;
private String basicMechanicalEngineeringLabGrade;
private String workshopPracticeGrade;
private double SGPA;
private double CGPA;

public Student(String regdNo, String name, String mathematicsGrade, String physicsGrade, String physicsLabGrade, String programmingLanguageUsingCGrade, String programmingLanguageUsingCLabGrade, String basicElectronicEngineeringGrade, String basicElectronicEngineeringLabGrade, String basicMechanicalEngineeringGrade, String basicMechanicalEngineeringLabGrade, String workshopPracticeGrade, double SGPA, double CGPA) {
        this.regdNo = regdNo;
        this.name = name;
        this.mathematicsGrade = mathematicsGrade;
        this.physicsGrade = physicsGrade;
        this.physicsLabGrade = physicsLabGrade;
        this.programmingLanguageUsingCGrade = programmingLanguageUsingCGrade;
        this.programmingLanguageUsingCLabGrade = programmingLanguageUsingCLabGrade;
        this.basicElectronicEngineeringGrade = basicElectronicEngineeringGrade;
        this.basicElectronicEngineeringLabGrade = basicElectronicEngineeringLabGrade;
        this.basicMechanicalEngineeringGrade = basicMechanicalEngineeringGrade;
        this.basicMechanicalEngineeringLabGrade = basicMechanicalEngineeringLabGrade;
        this.workshopPracticeGrade = workshopPracticeGrade;
        this.SGPA = SGPA;
        this.CGPA = CGPA;
    }

    public String getRegdNo() {
                return regdNo;
}

        public String getName() {
                return name;
        }

        public String getMathematicsGrade() {
                return mathematicsGrade;
        }

        public String getPhysicsGrade() {
                return physicsGrade;
        }

        public String getPhysicsLabGrade() {
                return physicsLabGrade;
        }

        public String getProgrammingLanguageUsingCGrade() {
                return programmingLanguageUsingCGrade;
        }

        public String getProgrammingLanguageUsingCLabGrade() {
                return programmingLanguageUsingCLabGrade;
        }

        public String getBasicElectronicEngineeringGrade() {
                return basicElectronicEngineeringGrade;
        }

        public String getBasicElectronicEngineeringLabGrade() {
                return basicElectronicEngineeringLabGrade;
        }

        public String getBasicMechanicalEngineeringGrade() {
                return basicMechanicalEngineeringGrade;
        }

        public String getBasicMechanicalEngineeringLabGrade() {
                return basicMechanicalEngineeringLabGrade;
        }

        public String getWorkshopPracticeGrade() {
                return workshopPracticeGrade;
        }

        public double getSGPA() {
                return SGPA;
        }

        public double getCGPA() {
                return CGPA;
        }
}
