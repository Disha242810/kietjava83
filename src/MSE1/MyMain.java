package MSE1;

public class MyMain {
    public static void main(String[] args) {
        try {
            Student s1 = new Student(1, "Alice", 80, 78, 90);
            Student s2 = new Student(2, "bob", 94, 87, 79);
            Student s3=new Student(3,"jack", -90,78,95);

            s1.displayGrade();
            s2.displayGrade();
            s3.displayGrade();
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

    }
}
