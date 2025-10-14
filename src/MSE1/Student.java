package MSE1;

class Student {
    private int rollNo;
    private String name;
    private double marks1, marks2, marks3;
    Student(int rollNo, String name, double marks1, double marks2, double marks3){
        this.rollNo = rollNo;
        this.name = name;
        if(marks1<0 || marks2<0 || marks3<0){
            throw new IllegalArgumentException("Marks can't be negative");
        }
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }
    double calculateAvg(){
        return (marks1+marks2+marks3)/3;
    }
    void displayGrade(){
        double avg = calculateAvg();
        char grade;
        if(avg>=80)
            grade = 'A';
        else if(avg>=60)
            grade = 'B';
        else
            grade = 'C';
    }

}
