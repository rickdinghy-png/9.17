import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] marks = new double[8];
        int passCount = 0;
        int failCount = 0;
        System.out.println("marks:");
        for (int i = 0; i < 8; i++) {
            System.out.print("student " + (i + 1) + ": ");
            marks[i] = scanner.nextDouble();
        }
        System.out.println("\nreport:");
        for (int i = 0; i < 8; i++) {
            if (marks[i] >= 50) {
                System.out.println("student " + (i + 1) + ":pass");
                passCount++;
            } else {
                System.out.println("student " + (i + 1) + ": file");
                failCount++;
            }}
        System.out.println("\ntotal passed: " + passCount);
        System.out.println("total failed: " + failCount);
    }}