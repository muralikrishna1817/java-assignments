
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class input {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        System.out.print("Enter student name: ");
        String name = br.readLine();

        int total = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter marks in subject " + i + ": ");
            int marks = Integer.parseInt(br.readLine());
            total = total + marks;
        }

        double percentage = (total / 500.0) * 100;

        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
    }
}
