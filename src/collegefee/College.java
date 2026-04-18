package collegefee;
public class College {
    static final String collegeName = "Lady Doak College";
    final double regFee;
    static int totalStudents = 0;
    College(double fee) 
    {
        regFee = fee;   
        totalStudents++;
    }
    static void displayCollegeDetails() {
        System.out.println("College Name: " + collegeName);
        System.out.println("Total Students: " + totalStudents);
    }
    void displayStudentFee() {
        System.out.println("Student Registration Fee: " + regFee);
    }
}
