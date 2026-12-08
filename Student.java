public class Student {
    private final int id;
    private String name;
    private double mathGrade, scienceGrade;

    private static int studentCount;

    public Student(int id, String name){
        this(id, name, 0.0, 0.0);
    }

    public Student(int id, String name, double mathGrade, double scienceGrade)  {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }
    public static int getStudentCount(){
        return studentCount;
    }

    public void setMathGrade(double mathGrade) {
        if(mathGrade >= 0 && mathGrade <= 100){
            this.mathGrade = mathGrade;
        }
        else{
            System.out.println("Invalid math grade");
        }
    }

    public void setScienceGrade(double scienceGrade) {
        if(scienceGrade >= 0 && scienceGrade <= 100){
            this.scienceGrade = scienceGrade;
        }
        else{
            System.out.println("Invalid science grade");
        }
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public double getAverage(){
        return (getScienceGrade() + getMathGrade()) / 2;
    }

    public String getStatus(){
        if(getAverage() >= 60){
            return "Pass";
        }
        else{
            return "Fail";
        }
    }

    public void displayInfo(){
        System.out.println("Student{ " + "ID: " + id
                + ", Name: " + name
                + ", Math Grade: " + mathGrade
                + ", Science Grade: " + scienceGrade
                + ", Average: " + getAverage()
                + ", Status: " + getStatus()
                + "}");
    }
}