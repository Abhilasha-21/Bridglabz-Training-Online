//Program to divide pens equally among students.

class prob5_DividePens {
    public static void main(String[] args) {

        // Store total pens and number of students
        int totalPens = 14;
        int numberOfStudents = 3;

        // Calculate pens per student
        int pensPerStudent = totalPens / numberOfStudents;

        // Calculate remaining pens
        int remainingPens = totalPens % numberOfStudents;

        // Display the result
        System.out.println("The Pen Per Student is " +
                pensPerStudent +
                " and the remaining pen not distributed is " +
                remainingPens);
    }
}
