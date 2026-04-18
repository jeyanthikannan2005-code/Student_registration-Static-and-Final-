
package collegefee;

public class CollegeFee {

    public static void main(String[] args) {
        College s1 = new College(35000);
        College s2 = new College(40000);
        College.displayCollegeDetails();
        s1.displayStudentFee();
        s2.displayStudentFee();
    }
    
}
