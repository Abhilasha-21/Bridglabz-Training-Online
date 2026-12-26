import java.util.Scanner;

//Program to calculate maximum number of handshakes among students.

class prob16_HandshakeCalculator {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept number of students
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        // Store divisor
        int divisor = 2;

        // Calculate maximum number of handshakes
        int maximumHandshakes =
                (numberOfStudents * (numberOfStudents - 1)) / divisor;

        // Display the result
        System.out.println("The maximum number of handshakes among " +
                numberOfStudents + " students is " +
                maximumHandshakes);

        input.close();
    }
}
