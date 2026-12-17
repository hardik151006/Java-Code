import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class ReverseArrayList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter the number of elements (n): ");
        int n = scanner.nextInt();

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            numbers.add(scanner.nextInt());
        }

        Collections.reverse(numbers);

        System.out.println("Elements in reverse order:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }

        scanner.close();
    }
}