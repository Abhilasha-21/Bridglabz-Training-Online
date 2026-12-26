import java.util.Scanner;

class GradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get marks for three subjects
        double physicsMarks = input.nextDouble();
        double chemistryMarks = input.nextDouble();
        double mathsMarks = input.nextDouble();

        // Calculate total and average percentage
        double totalMarks = physicsMarks + chemistryMarks + mathsMarks;
        double averageMarks = totalMarks / 3;

        String grade;
        String remarks;

        // Determine grade and remarks
        if (averageMarks >= 90) {
            grade = "A+";
            remarks = "Excellent";
        } else if (averageMarks >= 80) {
            grade = "A";
            remarks = "Very Good";
        } else if (averageMarks >= 70) {
            grade = "B";
            remarks = "Good";
        } else if (averageMarks >= 60) {
            grade = "C";
            remarks = "Average";
        } else if (averageMarks >= 50) {
            grade = "D";
            remarks = "Pass";
        } else {
            grade = "F";
            remarks = "Fail";
        }

        // Display result
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Average Mark: " + averageMarks);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        input.close();
    }
}