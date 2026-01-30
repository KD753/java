// this will count the number of vowels in a string but without repetition

import java.util.Scanner;
public class VowelCount2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();
        int count = 0;
        String vowels = "aeiou";
        String countedVowels = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (vowels.indexOf(ch) != -1 && countedVowels.indexOf(ch) == -1) {
                count++;
                countedVowels += ch;
            }
        }

        System.out.println("Number of unique vowels: " + count);
    sc.close();   
    }
}
