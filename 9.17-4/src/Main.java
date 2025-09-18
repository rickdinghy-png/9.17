import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] temperatures = new double[7];
        System.out.println("temperatures:");
        for (int i = 0; i < 7; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            temperatures[i] = scanner.nextDouble();
        }
        System.out.println("\nweather report:");
        System.out.println("average temperature: " + String.format("%.2f", calculateAverage(temperatures)));
        System.out.println("highest temperature: " + findHighest(temperatures));
        System.out.println("lowest temperature: " + findLowest(temperatures));
    }
    public static double calculateAverage(double[] temps) {
        double sum = 0;
        for (double temp : temps) {
            sum += temp;
        }
        return sum / temps.length;
    }
    public static double findHighest(double[] temps) {
        double highest = temps[0];
        for (double temp : temps) {
            if (temp > highest) {
                highest = temp;
            }}
        return highest;
    }
    public static double findLowest(double[] temps) {
        double lowest = temps[0];
        for (double temp : temps) {
            if (temp < lowest) {
                lowest = temp;
            }}
        return lowest;
    }}