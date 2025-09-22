import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);

        System.out.println("***** Enter Student Report System ***** ");
        System.out.println("\n");

        System.out.println("Enter Student Name: " );
        String name = scanner.nextLine();

        System.out.println("Enter Student Roll Number: ");
        int rollNumber = scanner.nextInt();

        System.out.println("Enter Student Marks: ");
        double marks = scanner.nextDouble();

        System.out.println("\n");
        System.out.println("--- Student Report ---");
        System.out.println("\n");
        System.out.println(" Student Name Is: " + name);
        System.out.println(" The Roll Number Is: " + rollNumber);
        System.out.println(" And The Marks Is: " + marks);
    try {
        BufferedWriter writer = new BufferedWriter(new FileWriter("C:\\Users\\User\\IdeaProjects\\myFile.txt", true));

        writer.write("Name: " + name);
        writer.newLine();

        writer.write("Roll Number: " + rollNumber);
        writer.newLine();

        writer.write("Marks: " + marks);
        writer.newLine();

        writer.newLine();
        writer.close();

        System.out.println("\nData successfully written to Desktop file!");
        System.out.println("\n");
        System.out.println("So What We Can Read Is: ");
        System.out.println("\n");
    }
    catch(Exception e){
        System.out.println("There is An Error!");
    }

    try {
        BufferedReader reader = new BufferedReader(new FileReader("C:\\Users\\User\\IdeaProjects\\myFile.txt"));

        String line;

        while ((line = reader.readLine()) != null){
            System.out.println(line);
        }
        reader.close();
    }
    catch(Exception e){
        System.out.println("Something Went Wrong!");
        }
        scanner.close();
    }
}
