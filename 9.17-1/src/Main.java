import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[10];
        int[] frequency = new int[5];
        System.out.println("10 integers:");
        for (int i = 0; i < 10; i++) {
            System.out.print("number " + (i + 1) + ": ");
            int num = scanner.nextInt();
            if (num >= 1 && num <= 5) {
                numbers[i] = num;
                frequency[num - 1]++;
            } else {
                System.out.println("no!!!");
                i--;
            }}
        System.out.println("\nfrequency of numbers:");
        for (int i = 0; i < 5; i++) {
            System.out.println((i + 1) + ": " + frequency[i] + " times");
        }}}