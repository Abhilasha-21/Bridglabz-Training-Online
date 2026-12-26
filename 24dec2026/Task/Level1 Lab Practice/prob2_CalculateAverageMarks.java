// Program to calculate Sam's average percentage marks in PCM.
class prob2_CalculateAverageMarks {
    public static void main(String[] args) {
        // Store subject marks
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        // Store total subjects and maximum marks
        int totalSubjects = 3;
        int maximumMarks = 100;
        // Calculate total marks
        int totalMarks = mathsMarks + physicsMarks + chemistryMarks;
        // Calculate average marks
        double averageMarks = (double) totalMarks / totalSubjects;
        // Calculate average percentage
        double averagePercentage = averageMarks / maximumMarks * 100;
        // Display the result
        System.out.println("Sam's average mark in PCM is " +
                averagePercentage + "%");
    }
}
