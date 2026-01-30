import java.util.Scanner;
class Solution {
    public int divide(int divisor, int dividend) {
        // int sum = 0;
        int count = 0;
        for (int i = 1; i <= dividend; i=i+divisor) {
            // sum += divisor;
            count++;
        }
        return count;
    }
}
public class NoOperator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the dividend:");
        int dividend = sc.nextInt();
        System.out.println("enter the divisor:");
        int divisor = sc.nextInt();
        sc.close();
        Solution sol = new Solution();
        int result = sol.divide(divisor,dividend);
        System.out.println("Result: " + result); // Output: Result: 5
    }
}
