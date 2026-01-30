import java.util.Scanner;
public class DuplicateElements {
    public static void main(String[] args) {
        // int[] array1 = {1, 2, 3, 2, 4};
        // int[] array2 = {3, 4, 5, 6};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of first array: ");
        int size1 = sc.nextInt();
        int[] array1 = new int[size1];
        System.out.println("Enter elements of first array:");
        for (int i = 0; i < size1; i++) {
            array1[i] = sc.nextInt();
        }
        System.out.print("Enter size of second array: ");
        int size2 = sc.nextInt();
        int[] array2 = new int[size2];
        System.out.println("Enter elements of second array:");
        for (int i = 0; i < size2; i++) {
            array2[i] = sc.nextInt();
        }

        System.out.println("Duplicate elements:");
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array2.length; j++) {
                if (array1[i] == array2[j]) {
                    System.out.print(array1[i]+" ,");
                }
            }
        }
        sc.close();
    }
}
