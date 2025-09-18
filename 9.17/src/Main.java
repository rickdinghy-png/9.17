import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] marks = new double[10];
        System.out.println("marks for students:");
        for (int i = 0; i < 10; i++) {
            System.out.print("student " + (i + 1) + ": ");
            marks[i] = scanner.nextDouble();
        }
        System.out.println("\nreport:");
        System.out.println("average mark: " + String.format("%.2f", calculateAverage(marks)));
        System.out.println("highest mark: " + findHighest(marks));
        System.out.println("lowest mark: " + findLowest(marks));
    }
    public static double calculateAverage(double[] marks) {
        double sum = 0;
        for (double mark : marks) {
            sum += mark;
        }
        return sum / marks.length;
    }
    public static double findHighest(double[] marks) {
        double highest = marks[0];
        for (double mark : marks) {
            if (mark > highest) {
                highest = mark;
            }}
        return highest;
    }
    public static double findLowest(double[] marks) {
        double lowest = marks[0];
        for (double mark : marks) {
            if (mark < lowest) {
                lowest = mark;
            }}
        return lowest;
    }}