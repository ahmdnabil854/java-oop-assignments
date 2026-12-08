    import java.util.Scanner;

    public class Main
    {
        static Scanner input = new Scanner(System.in);

        public static void displayAll(Student[] students){
            System.out.println("Number of students: " + Student.getStudentCount() + "\n");

            for(Student student : students){
                student.displayInfo();
            }
        }
        public static void displayStudent(int studentID,  Student[] student){
            for(int i = 0; i < student.length; i++){
                if(studentID == student[i].getId()){
                    student[i].displayInfo();
                    return;
                }
            }
            System.out.println("Student with ID: " + studentID + " not found");
        }
        public static void updateGrades(int studentID, Student[] student){
            for(Student s : student){
                if(studentID == s.getId()){
                    double mathGrade =  readGrade("Math");
                    double scienceGrade =  readGrade("Science");

                    s.setMathGrade(mathGrade);
                    s.setScienceGrade(scienceGrade);
                    return;
                }
            }
            System.out.println("Student with ID: " + studentID + " not found");
        }
        public static void highestAverage(Student[] student){
            Student highest = student[0];
            for(Student s : student){
                if(highest.getAverage() < s.getAverage()){
                    highest = s;
                }
            }
            System.out.println("Highest Average Grade is: ");
            highest.displayInfo();
        }
        public static void displayPassedStudents(Student[] student){
            boolean flag = false;
            for(Student s : student){
                if(s.getAverage() >= 60){
                    s.displayInfo();
                    flag = true;
                }
            }

            if(!flag)
                System.out.println("No students passed");
        }
        public static void totalPassFail(Student[] student){
            int pass = 0, fail = 0;
            for(Student s : student){
                if(s.getStatus().equals("Pass"))
                    pass++;
                else
                    fail++;
            }

            System.out.println("Passed: " + pass);
            System.out.println("Failed: " + fail);
        }

        public static void displaySortedByAverage(Student[] student) {
            Student[] sorted = new Student[student.length];

            for (int i = 0; i < student.length; i++) {
                sorted[i] = student[i];
            }

            for (int i = 0; i < sorted.length - 1; i++) {
                for (int j = 0; j < sorted.length - 1 - i; j++) {
                    if (sorted[j].getAverage() < sorted[j + 1].getAverage()) {
                        Student temp = sorted[j];
                        sorted[j] = sorted[j + 1];
                        sorted[j + 1] = temp;
                    }
                }
            }

            for (Student s : sorted) {
                s.displayInfo();
            }
        }

        public static boolean isIdUsed(Student[] student, int id){
            for(int i = 0; i < Student.getStudentCount(); i++){
                if(student[i].getId() == id){
                    return true;
                }
            }
            return false;
        }
        public static double readGrade(String subject){
            double grade;
            do {
                System.out.print("Enter " + subject + " grade: ");
                grade = input.nextDouble();
                if(grade < 0 || grade > 100){
                    System.out.println("Grade must be between 0 and 100");
                }
            }while(grade < 0 || grade > 100);

            return grade;
        }

        public static void printMenu(){
            System.out.println("1 · Display all");
            System.out.println("2 · Search by ID");
            System.out.println("3 · Update grades");
            System.out.println("4 · Highest average");
            System.out.println("5 · Display passed students");
            System.out.println("6 · Pass/fail totals");
            System.out.println("7 . Display students sorted from highest to lowest average");
            System.out.println("0 . Exit");
        }
        public static void runMenu(Student[] student){
            byte choice;
            int studentID;

            do {
                printMenu();
                choice = input.nextByte();

                switch(choice){
                    case 1:
                        displayAll(student);
                        break;
                    case 2:
                        System.out.print("Enter ID: ");
                        studentID = input.nextInt();
                        displayStudent(studentID, student);
                        break;
                    case 3:
                        System.out.print("Enter ID: ");
                        studentID = input.nextInt();
                        updateGrades(studentID, student);
                        break;
                    case 4:
                        highestAverage(student);
                        break;
                    case 5:
                        displayPassedStudents(student);
                        break;
                    case 6:
                        totalPassFail(student);
                        break;
                    case 7:
                        displaySortedByAverage(student);
                        break;
                    case 0:
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } while(choice != 0);
        }

        public static void main(String[] args)
        {
            int n;
            do {
                System.out.print("Enter number of students: ");
                n = input.nextInt();
            } while (n <= 0);

            Student student[] = new Student[n];

            for(int i = 0; i < n; i++){

                int id;
                do{
                    System.out.print("Enter ID: ");
                    id = input.nextInt();

                    if (isIdUsed(student, id)) {
                        System.out.println("This ID is already used.");
                    }

                }while(isIdUsed(student, id));

                System.out.print("Enter name: ");
                String name = input.next();

                double mathGrade =  readGrade("Math");

                double scienceGrade =  readGrade("Science");

                student[i] =  new Student(id, name, mathGrade, scienceGrade);
            }

            runMenu(student);
        }
    }