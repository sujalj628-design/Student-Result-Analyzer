//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main()throws IOException {
    Scanner sc = new Scanner(System.in);
    CSVReader csvReader=new CSVReader();
    ArrayList<Student> students=csvReader.readCSV();
    StudentService studentService=new StudentService(students);

    while (true){
        System.out.println("\n======WELCOME TO STUDENT RESULT ANALYZER======");
        System.out.println("                 SERVICES     "
        +("\n1. DISPLAY THE STUDENT LIST")
        +("\n2. SEARCH STUDENT DETAILS BY NAME")
        +("\n3. SEARCH STUDENT DETAILS BY REGISTRATION NUMBER")
        +("\n4. DISPLAY TOPPER OF THE CLASS")
        +("\n5. DISPLAY THE LOWEST OF THE CLASS")
        +("\n6. AVERAGE CGPA AND SGPA OF THE SEMESTER")
                +("\n7. SGPA COMPARATOR")
        +("\n8. EXIST"));

        int choice;
        System.out.print("\nENTER THE CHOICE : ");
       if (sc.hasNextInt()){
           choice =sc.nextInt();
       }
       else {
           System.out.println("ENTER VALID CHOICE FROM 1 TO 7");
           continue;
       }
        sc.nextLine();  //After reading the choice, consume the leftover newline

       switch (choice){
           case 1:
               System.out.println("======STUDENT LIST=====");
               studentService.displayAllStudents();
               break;

           case 2:
               System.out.print("\nENTER THE NAME OF THE STUDENT : ");
               String name=sc.nextLine();

              studentService.searchByName(name);
               break;

           case 3:
               System.out.print("\nENTER THE REGISTRATION NUMBER OF THE STUDENT : ");
               String num=sc.nextLine();

              studentService.searchByRegistrationNumber(num);
               break;

           case 4:
               studentService.getTopper();
               break;

           case 5:
              studentService.getLowestSGPA();
              break;

           case 6:
               studentService.averageCGPA_SGPA();
               break;

           case 7:
               System.out.print("\nENTER THE SGPA : ");
               double read=sc.nextDouble();
               studentService.avobeSgpa(read);
               break;

           case 8:
               System.out.println("=====EXIST=====");
               break;

           default:
               System.out.println("ENTER VALID CHOICE 1-7");
       }
       if (choice==8)
           break;
    }

}


