import java.util.Scanner;
import java.util.Arrays;

public class SearchProgram {

    // -------- Linear Search --------
    public static int linearSearch(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    // -------- Binary Search (Iterative) --------
    public static int binarySearchIterative(int arr[], int low, int high, int key) {
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key)
                return mid;
            if (arr[mid] < key)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    // -------- Binary Search (Recursive) --------
    public static int binarySearchRecursive(int arr[], int low, int high, int key) {
        if (low > high)
            return -1;

        int mid = (low + high) / 2;

        if (arr[mid] == key)
            return mid;
        else if (arr[mid] < key)
            return binarySearchRecursive(arr, mid + 1, high, key);
        else
            return binarySearchRecursive(arr, low, mid - 1, key);
    }

    // -------- Main Method --------
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("\nChoose Search Method:");
        System.out.println("1. Linear Search");
        System.out.println("2. Binary Search (Iterative)");
        System.out.println("3. Binary Search (Recursive)");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        int result = -1;

        switch (choice) {
            case 1:
                result = linearSearch(arr, key);
                break;

            case 2:
                Arrays.sort(arr);
                result = binarySearchIterative(arr, 0, n - 1, key);
                break;

            case 3:
                Arrays.sort(arr);
                result = binarySearchRecursive(arr, 0, n - 1, key);
                break;

            default:
                System.out.println("Invalid Choice!");
                sc.close();
                return;
        }

        if (result == -1)
            System.out.println("Element not found.");
        else
            System.out.println("Element found at index: " + result);

        sc.close();
    }
}

